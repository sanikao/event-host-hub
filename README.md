# TamadaHub (event-host-hub)

**TamadaHub** is a web platform for finding, booking and reviewing event hosts (tamadas) in Kyrgyzstan.
Customers browse a catalog of hosts, filter by city / language / price, open a host profile,
leave a review and send a booking request. Administrators manage hosts, process booking requests
and moderate reviews.

GitHub: https://github.com/sanikao/event-host-hub

## Domain

| Entity | Description | Relationship |
|---|---|---|
| `Host` | Event host: name, city, languages, specialization, price, experience, availability, average rating | 1 host → N reviews, 1 host → N bookings |
| `Review` | Customer review with rating 1–5 and comment | N:1 to Host |
| `BookingRequest` | Booking request: client name, phone, event date and type, status (`PENDING` / `APPROVED` / `REJECTED`) | N:1 to Host |
| `Category` | Event category: Wedding, Toy, Corporate, Gala, Birthday, Banquet | **N:M** to Host via the join table `host_categories` |

All entities use private fields with getters/setters (encapsulation) and override `equals()`, `hashCode()` (by `id`) and `toString()`.

Business rules (service layer):
- a host must have a name, a city, a price > 0 and non‑negative experience;
- a review needs an author, a comment and a rating from 1 to 5; after each review the host's average rating is recalculated;
- a booking is accepted only for an available host and requires name, phone and date;
- booking status can only be `PENDING`, `APPROVED` or `REJECTED`;
- errors are thrown as `HostNotFoundException` / `InvalidDataException` and shown on an error page by `GlobalExceptionHandler`.

## Tech stack

- Java 21, Maven
- Spring Boot 4.2 (Spring Web, Thymeleaf, Spring JDBC / `JdbcTemplate`)
- SQLite (`sqlite-jdbc`), schema and seed data in `schema.sql` / `data.sql`

## Architecture

```
src/main/java/com/example/event_host_hub
├── model        Host, Review, BookingRequest, Category
├── repository   HostRepository, ReviewRepository, BookingRepository, CategoryRepository (interfaces)
│                JdbcHostRepository, JdbcReviewRepository, JdbcBookingRepository, JdbcCategoryRepository (JdbcTemplate)
├── service      HostService, ReviewService, BookingService (business rules, validation)
├── controller   CustomerController, AdminController, HomeController
└── exception    HostNotFoundException, InvalidDataException, GlobalExceptionHandler
src/main/resources
├── application.properties
├── schema.sql   tables hosts, reviews, bookings, categories, host_categories
├── data.sql     seed data
└── templates    Thymeleaf pages
```

All dependencies are wired through **constructor injection** (Spring IoC); each layer talks only to the layer below it.

## Build and run

Requirements: JDK 21 (Spring Boot 4.2 supports Java 17–26).

```bash
mvn spring-boot:run
# or with the Maven wrapper
./mvnw spring-boot:run
```

Then open http://localhost:8080/hosts

The SQLite file `event_host_hub.db` is created in the project folder. Tables are recreated and seed data is loaded on every start.

## Endpoints

### Customer UI
| Method | URL | Description |
|---|---|---|
| GET | `/` | Redirect to the catalog |
| GET | `/hosts` | Host catalog, filters: `?city=`, `?language=`, `?maxPrice=`, `?category=` |
| GET | `/hosts/{id}` | Host profile, reviews, bookings, price estimate `?hours=` |
| POST | `/hosts/{id}/reviews` | Add a review |
| POST | `/hosts/{id}/bookings` | Send a booking request |

### Admin Panel
| Method | URL | Description |
|---|---|---|
| GET | `/admin/hosts` | List of hosts + add form |
| POST | `/admin/hosts/add` | Add a host (with categories `categoryIds`) |
| GET | `/admin/hosts/edit/{id}` | Edit form |
| POST | `/admin/hosts/update/{id}` | Save changes (including categories) |
| GET | `/admin/hosts/delete/{id}` | Delete a host |
| GET | `/admin/bookings` | All bookings and reviews |
| POST | `/admin/bookings/{id}/status` | Change booking status |
| GET | `/admin/reviews/delete/{id}` | Delete a review |
