# Step-by-Step Setup Guide

## Requirements

- Java 17 or later
- Maven 3.9 or later
- MongoDB Atlas account
- IntelliJ IDEA or VS Code

## IntelliJ IDEA

1. Open the root folder.
2. Wait for Maven import to finish.
3. Add environment variables to the backend run configuration:
   - `MONGODB_URI`
   - `JWT_SECRET`
4. Run `TravelAgencyBackendApplication`.
5. Run `DesktopApplication`.

## VS Code

1. Install Java Extension Pack.
2. Open the root folder.
3. Run:

```powershell
cd backend
mvn spring-boot:run
```

4. In another terminal:

```powershell
cd frontend
mvn exec:java
```

## Booking Test Flow

1. Login as `customer@travel.com`.
2. Open Packages.
3. Select a package and click Book Selected.
4. Enter a future travel date and traveler count.
5. Copy the booking ID from the confirmation.
6. Open Payments.
7. Paste booking ID and simulate payment.
8. Login as admin to view dashboard and all bookings.
