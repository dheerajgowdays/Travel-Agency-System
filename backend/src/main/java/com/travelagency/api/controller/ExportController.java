package com.travelagency.api.controller;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import com.travelagency.api.exception.ResourceNotFoundException;
import com.travelagency.api.repository.BookingRepository;
import com.travelagency.api.repository.PaymentRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;

@RestController
@RequestMapping("/api/export")
@CrossOrigin("*")
public class ExportController {
    private final PaymentRepository payments;
    private final BookingRepository bookings;

    public ExportController(PaymentRepository payments, BookingRepository bookings) {
        this.payments = payments;
        this.bookings = bookings;
    }

    @GetMapping("/receipt/{bookingId}.pdf")
    public void receipt(@PathVariable String bookingId, HttpServletResponse response) throws Exception {
        var payment = payments.findByBookingId(bookingId).stream().findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found for booking"));
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=receipt-" + bookingId + ".pdf");
        Document document = new Document();
        PdfWriter.getInstance(document, response.getOutputStream());
        document.open();
        document.add(new Paragraph("Travel Agency Booking Receipt"));
        document.add(new Paragraph("Booking ID: " + payment.getBookingId()));
        document.add(new Paragraph("Transaction ID: " + payment.getTransactionId()));
        document.add(new Paragraph("Payment Method: " + payment.getMethod()));
        document.add(new Paragraph("GST Amount: " + payment.getGstAmount()));
        document.add(new Paragraph("Total Paid: " + payment.getAmount()));
        document.close();
    }

    @GetMapping("/bookings.xlsx")
    @PreAuthorize("hasRole('ADMIN')")
    public void bookingReport(HttpServletResponse response) throws Exception {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=booking-report.xlsx");
        try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            var sheet = workbook.createSheet("Bookings");
            var header = sheet.createRow(0);
            String[] cols = {"Booking ID", "Customer ID", "Package ID", "Travel Date", "Travelers", "Total", "Payment", "Status"};
            for (int i = 0; i < cols.length; i++) header.createCell(i).setCellValue(cols[i]);
            int rowIndex = 1;
            for (var booking : bookings.findAll()) {
                var row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(booking.getBookingId());
                row.createCell(1).setCellValue(booking.getCustomerId());
                row.createCell(2).setCellValue(booking.getPackageId());
                row.createCell(3).setCellValue(String.valueOf(booking.getTravelDate()));
                row.createCell(4).setCellValue(booking.getTravelerCount());
                row.createCell(5).setCellValue(booking.getTotalPrice());
                row.createCell(6).setCellValue(String.valueOf(booking.getPaymentStatus()));
                row.createCell(7).setCellValue(String.valueOf(booking.getBookingStatus()));
            }
            for (int i = 0; i < cols.length; i++) sheet.autoSizeColumn(i);
            workbook.write(out);
            response.getOutputStream().write(out.toByteArray());
        }
    }
}
