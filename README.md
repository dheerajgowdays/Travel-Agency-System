# Travel Agency & Tour Package Booking System

A complete Java desktop + REST API travel booking management system.

## Tech Stack

- Frontend: Java Swing, FlatLaf, JFreeChart
- Backend: Spring Boot REST API
- Database: MongoDB Atlas with MongoDB URI
- Security: JWT authentication and BCrypt password hashing
- Build: Maven multi-module project

## Project Structure

```text
travel-agency-booking-system
├── backend
│   ├── controller      REST APIs
│   ├── service         Business logic
│   ├── repository      Spring Data MongoDB repositories
│   ├── model           MongoDB document classes
│   ├── dto             Request/response DTOs
│   ├── security        JWT filter and token service
│   ├── exception       Global error handling
│   └── config          Security and seed data
├── frontend
│   ├── api             REST client and session
│   └── ui              Swing screens and theme
├── docs
└── postman
```

## MongoDB Atlas Setup

1. Create a free MongoDB Atlas cluster.
2. Create a database user and password.
3. Add your IP address to Network Access.
4. Copy the connection URI.
5. Set it before running the backend:

```powershell
$env:MONGODB_URI="mongodb+srv://username:password@cluster.mongodb.net/travelagency?retryWrites=true&w=majority"
$env:JWT_SECRET="replace-with-a-long-secret-key-of-at-least-32-characters"
```

You can also paste the URI in `backend/src/main/resources/application.properties` for college-demo use.

## Run Backend

```powershell
cd backend
mvn spring-boot:run
```

Backend runs on `http://localhost:8080`.

## Run Desktop Frontend

Open a second terminal:

```powershell
cd frontend
mvn exec:java
```

## Sample Accounts

The backend creates these accounts automatically on first startup:

- Admin: `admin@travel.com` / `Admin@123`
- Customer: `customer@travel.com` / `Customer@123`

## Main API Endpoints

| Module | Method | Endpoint |
|---|---:|---|
| Auth | POST | `/api/auth/register` |
| Auth | POST | `/api/auth/login` |
| Auth | POST | `/api/auth/forgot-password` |
| Packages | GET | `/api/packages` |
| Packages | GET | `/api/packages/search?destination=Goa` |
| Packages | POST | `/api/packages` |
| Packages | PUT | `/api/packages/{id}` |
| Packages | DELETE | `/api/packages/{id}` |
| Bookings | POST | `/api/bookings` |
| Bookings | GET | `/api/bookings/mine` |
| Bookings | GET | `/api/bookings` |
| Bookings | PATCH | `/api/bookings/{id}/status?status=CONFIRMED` |
| Payments | POST | `/api/payments` |
| Reports | GET | `/api/reports/dashboard` |
| Reports | GET | `/api/reports/popular-destinations` |
| Export | GET | `/api/export/receipt/{bookingId}.pdf` |
| Export | GET | `/api/export/bookings.xlsx` |
| Wishlist | GET | `/api/wishlist` |
| Wishlist | POST | `/api/wishlist/{packageId}` |
| Customers | GET | `/api/customers/profile` |

## Collections

MongoDB collections used by the system:

- `users`
- `packages`
- `bookings`
- `payments`
- `customers` concept is represented by `users` with role `CUSTOMER`
- `reviews`
- `wishlist`
- `notifications`

## Features Implemented

- Admin and customer login
- Registration and forgot-password simulation
- JWT security filter
- BCrypt password encryption
- Role-based API access
- Package CRUD
- Package search and budget filtering
- Booking workflow with seat validation
- Payment simulation with 5% GST and transaction ID
- PDF receipt download endpoint
- Excel booking report export endpoint
- Dashboard analytics
- Popular destination report
- Wishlist endpoints
- Notification document creation after booking status changes
- Customer profile API
- Professional Swing UI with sidebar, dashboard cards, tables, dialogs, and JFreeChart

## Notes for Extension

The project is structured for easy expansion. Good next additions are real email SMTP, cloud image upload, PDF invoice download endpoints, Excel report exports, and WebSocket-based booking status updates.
# Travel-Agency-System
