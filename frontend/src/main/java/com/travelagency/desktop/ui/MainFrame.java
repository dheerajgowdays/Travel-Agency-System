package com.travelagency.desktop.ui;

import com.fasterxml.jackson.databind.JsonNode;
import com.travelagency.desktop.api.ApiClient;
import com.travelagency.desktop.api.Session;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class MainFrame extends JFrame {
    private final ApiClient api = new ApiClient();
    private final JPanel content = new JPanel(new CardLayout());

    public MainFrame() {
        setTitle("Travel Agency & Tour Package Booking System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1220, 760);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(sidebar(), BorderLayout.WEST);
        content.setBackground(Theme.BG);
        add(content, BorderLayout.CENTER);
        addPage("Dashboard", dashboardPage());
        addPage("Packages", packagesPage());
        addPage("Bookings", bookingsPage());
        addPage("Payments", paymentsPage());
        addPage("Reports", reportsPage());
        addPage("Profile", profilePage());
        showPage("Dashboard");
    }

    private JPanel sidebar() {
        JPanel side = new JPanel(new GridLayout(0, 1, 0, 8));
        side.setPreferredSize(new Dimension(230, 0));
        side.setBackground(Theme.NAVY);
        side.setBorder(new EmptyBorder(24, 16, 24, 16));
        JLabel logo = new JLabel("<html><b style='color:white;font-size:18px;'>TravelPro</b><br><span style='color:#c9d6e8;'>" + Session.name() + "</span></html>");
        side.add(logo);
        for (String page : new String[]{"Dashboard", "Packages", "Bookings", "Payments", "Reports", "Profile"}) {
            JButton b = new JButton(page);
            b.setForeground(Color.WHITE);
            b.setBackground(Theme.NAVY);
            b.setFocusPainted(false);
            b.addActionListener(e -> showPage(page));
            side.add(b);
        }
        JButton logout = Theme.button("Logout");
        logout.addActionListener(e -> { Session.clear(); dispose(); new LoginFrame().setVisible(true); });
        side.add(logout);
        return side;
    }

    private void addPage(String name, JPanel page) {
        content.add(page, name);
    }

    private void showPage(String name) {
        ((CardLayout) content.getLayout()).show(content, name);
    }

    private JPanel dashboardPage() {
        JPanel page = page("Dashboard");
        JPanel cards = new JPanel(new GridLayout(1, 4, 14, 14));
        cards.setOpaque(false);
        try {
            JsonNode stats = Session.isAdmin() ? api.get("/reports/dashboard") : null;
            cards.add(metric("Bookings", stats == null ? "My trips" : stats.path("totalBookings").asText()));
            cards.add(metric("Packages", stats == null ? "Explore" : stats.path("totalPackages").asText()));
            cards.add(metric("Customers", stats == null ? "Profile" : stats.path("totalCustomers").asText()));
            cards.add(metric("Revenue", stats == null ? "Receipts" : "₹" + stats.path("monthlyRevenue").asDouble()));
        } catch (Exception ex) {
            cards.add(metric("Backend", "Start API"));
        }
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(12, "Bookings", "Goa");
        dataset.addValue(9, "Bookings", "Manali");
        dataset.addValue(7, "Bookings", "Jaipur");
        dataset.addValue(5, "Bookings", "Kerala");
        page.add(cards, BorderLayout.NORTH);
        page.add(new ChartPanel(ChartFactory.createBarChart("Booking Analytics", "Destination", "Bookings", dataset)), BorderLayout.CENTER);
        return page;
    }

    private JPanel packagesPage() {
        JPanel page = page("Packages");
        DefaultTableModel model = table("ID", "Package", "Destination", "Duration", "Price", "Seats", "Rating");
        JTable table = new JTable(model);
        loadPackages(model, "");
        JPanel tools = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField search = new JTextField(24);
        JButton find = Theme.button("Search");
        JButton book = Theme.button("Book Selected");
        JButton add = Theme.button("Add Package");
        tools.add(search); tools.add(find); tools.add(book);
        if (Session.isAdmin()) tools.add(add);
        find.addActionListener(e -> loadPackages(model, search.getText()));
        book.addActionListener(e -> bookSelected(table));
        add.addActionListener(e -> addPackage(model));
        page.add(tools, BorderLayout.NORTH);
        page.add(new JScrollPane(table), BorderLayout.CENTER);
        return page;
    }

    private JPanel bookingsPage() {
        JPanel page = page("Bookings");
        DefaultTableModel model = table("ID", "Package ID", "Travel Date", "Travelers", "Total", "Payment", "Status");
        JTable table = new JTable(model);
        loadBookings(model);
        JButton refresh = Theme.button("Refresh");
        refresh.addActionListener(e -> loadBookings(model));
        page.add(refresh, BorderLayout.NORTH);
        page.add(new JScrollPane(table), BorderLayout.CENTER);
        return page;
    }

    private JPanel paymentsPage() {
        JPanel page = page("Payments");
        JTextField bookingId = new JTextField(24);
        JComboBox<String> method = new JComboBox<>(new String[]{"UPI", "CREDIT_CARD", "DEBIT_CARD", "NET_BANKING", "CASH"});
        JButton pay = Theme.button("Simulate Payment");
        JTextArea output = new JTextArea();
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Booking ID")); form.add(bookingId); form.add(method); form.add(pay);
        pay.addActionListener(e -> {
            try {
                JsonNode p = api.post("/payments", ApiClient.map("bookingId", bookingId.getText(), "method", method.getSelectedItem()));
                output.setText("Payment successful\nTransaction: " + p.path("transactionId").asText() + "\nAmount with GST: ₹" + p.path("amount").asDouble());
            } catch (Exception ex) { output.setText(ex.getMessage()); }
        });
        page.add(form, BorderLayout.NORTH);
        page.add(new JScrollPane(output), BorderLayout.CENTER);
        return page;
    }

    private JPanel reportsPage() {
        JPanel page = page("Reports");
        JTextArea area = new JTextArea("Reports and analytics\n\nMonthly revenue\nPopular destinations\nSeasonal booking trends\nPDF/Excel export endpoints can be extended from ReportService.");
        JButton load = Theme.button("Load Popular Destinations");
        load.addActionListener(e -> {
            try { area.setText(api.get("/reports/popular-destinations").toPrettyString()); }
            catch (Exception ex) { area.setText(ex.getMessage()); }
        });
        page.add(load, BorderLayout.NORTH);
        page.add(new JScrollPane(area), BorderLayout.CENTER);
        return page;
    }

    private JPanel profilePage() {
        JPanel page = page("Profile");
        JTextArea area = new JTextArea();
        try { area.setText(api.get("/customers/profile").toPrettyString()); }
        catch (Exception ex) { area.setText(ex.getMessage()); }
        page.add(new JScrollPane(area), BorderLayout.CENTER);
        return page;
    }

    private JPanel page(String title) {
        JPanel page = new JPanel(new BorderLayout(14, 14));
        page.setBackground(Theme.BG);
        page.setBorder(new EmptyBorder(24, 24, 24, 24));
        page.add(Theme.title(title), BorderLayout.PAGE_START);
        return page;
    }

    private JPanel metric(String title, String value) {
        JPanel card = Theme.card();
        card.add(new JLabel("<html><span style='color:#6b7280;'>" + title + "</span><br><b style='font-size:24px;color:#122340;'>" + value + "</b></html>"));
        return card;
    }

    private DefaultTableModel table(String... cols) {
        return new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
    }

    private void loadPackages(DefaultTableModel model, String destination) {
        model.setRowCount(0);
        JsonNode data = destination == null || destination.isBlank() ? api.get("/packages") : api.get("/packages/search?destination=" + destination.replace(" ", "%20"));
        JsonNode rows = data.has("content") ? data.path("content") : data;
        rows.forEach(p -> model.addRow(new Object[]{p.path("packageId").asText(), p.path("packageName").asText(), p.path("destination").asText(), p.path("duration").asText(), p.path("price").asDouble(), p.path("availableSeats").asInt(), p.path("ratings").asDouble()}));
    }

    private void loadBookings(DefaultTableModel model) {
        model.setRowCount(0);
        JsonNode rows = api.get(Session.isAdmin() ? "/bookings" : "/bookings/mine");
        rows.forEach(b -> model.addRow(new Object[]{b.path("bookingId").asText(), b.path("packageId").asText(), b.path("travelDate").asText(), b.path("travelerCount").asInt(), b.path("totalPrice").asDouble(), b.path("paymentStatus").asText(), b.path("bookingStatus").asText()}));
    }

    private void bookSelected(JTable table) {
        int row = table.getSelectedRow();
        if (row < 0) return;
        String packageId = table.getValueAt(row, 0).toString();
        JTextField date = new JTextField(LocalDate.now().plusDays(15).toString());
        JTextField count = new JTextField("2");
        Object[] fields = {"Travel Date yyyy-mm-dd", date, "Travelers", count};
        if (JOptionPane.showConfirmDialog(this, fields, "Create Booking", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            JsonNode booking = api.post("/bookings", ApiClient.map("packageId", packageId, "travelDate", date.getText(), "travelerCount", Integer.parseInt(count.getText())));
            JOptionPane.showMessageDialog(this, "Booking created: " + booking.path("bookingId").asText());
        }
    }

    private void addPackage(DefaultTableModel model) {
        JTextField name = new JTextField(); JTextField dest = new JTextField(); JTextField price = new JTextField(); JTextField seats = new JTextField();
        Object[] fields = {"Name", name, "Destination", dest, "Price", price, "Seats", seats};
        if (JOptionPane.showConfirmDialog(this, fields, "Add Package", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            api.post("/packages", ApiClient.map("packageName", name.getText(), "destination", dest.getText(), "duration", "3D/2N", "price", Double.parseDouble(price.getText()), "availableSeats", Integer.parseInt(seats.getText()), "hotelName", "Partner Hotel", "transportType", "Cab", "ratings", 4.5));
            loadPackages(model, "");
        }
    }
}
