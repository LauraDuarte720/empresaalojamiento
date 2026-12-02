# Book Your Stay

Book Your Stay is a Java desktop application for booking houses, apartments, and hotel rooms in Colombia. Guests can search for a stay, pay from an in-app wallet, and receive a PDF invoice. Property administrators manage listings, rooms, and discounts, and use occupancy and revenue reports to see how each property performs.

## Team contributions

Laura and Joab built the desktop application together, from the JavaFX screens to the services that run them and the files that store their data. Their work covers the guest’s full stay, from account registration and property search to wallet payments, reservations, cancellations, and reviews. On the administrator side, it covers properties, rooms, offers, and reporting.

- **Laura Camila Duarte Quiceno** built the property and offer management tools and the occupancy and revenue reports. On the guest side, she developed account activation, notifications, search filters, and wallet checkout. She also wrote the 11 JUnit service tests.
- **Joab Leandro Suarez Correa** built the core domain model, repositories, and reservation service. He connected search to the catalog, added room-level booking, password recovery, and emailed PDF invoices, and developed MySQL persistence on the separate [database branch](https://github.com/LauraDuarte720/empresaalojamiento/tree/master-db).

## Run the application

You need **JDK 21**, a graphical desktop, and internet access for the first build. The included Maven Wrapper downloads Maven 3.8.5 and the project dependencies. The demo runs locally with the sample catalog and two active accounts included in the repository.

```sh
git clone https://github.com/LauraDuarte720/empresaalojamiento.git
cd empresaalojamiento
```

Run the command for your system from the repository root so the application can find its data and images.

| Platform | Start the application | Run the tests |
| --- | --- | --- |
| Windows PowerShell | `.\mvnw.cmd javafx:run` | `.\mvnw.cmd test` |
| Linux or macOS | `./mvnw javafx:run` | `./mvnw test` |

### Demo accounts

Both accounts are active in the bundled demo data. From the welcome screen, select **Ir a pantalla de inicio**, then **Ingresar → Iniciar Sesion** and enter one of these local application logins.

| Role | Email | Password |
| --- | --- | --- |
| Guest | `suarezjoab2706@gmail.com` | `Contrasena123*` |
| Administrator | `joablsuarez@gmail.com` | `Contrasena123*` |

**Try a booking.** Sign in as the guest and open **Ver alojamientos**. Choose a property (and a room for a hotel), enter dates and a guest count, then select **Pagar Reserva**. The booking appears under **Ver reservas** and the PDF invoice in `facturas/`. Sign in as the administrator to explore property management and reporting.

## Main features

| Area | What users can do |
| --- | --- |
| Guest accounts | Register, activate an account by email, recover a password, update profile details, and top up a wallet. |
| Search and booking | Combine catalog filters, compare nightly rates, and book a property or a specific hotel room. Checkout checks dates, capacity, and wallet balance. |
| After booking | View reservations and invoices, cancel before the arrival date, and rate or review a stay after departure. |
| Property management | Create and edit listings with photos and amenities, manage hotel rooms and capacity, and schedule percentage discounts. |
| Reporting | Inspect yearly occupancy and revenue for one property and compare revenue across property types. |

## Architecture

The application runs in one Java process. `HelloApplication` loads the first JavaFX view from FXML. Screen controllers share an `EmpresaAlojamientoServicio` instance through `ControladorPrincipal`. This service coordinates business rules across the domain services and repositories.

For example, at checkout `CrearReservaControlador` passes the dates, guest count, and property or room selection to the service. It checks for conflicting reservations and calculates the subtotal from the nightly rate, number of nights, and any additional property fee. A discount applies when the offer starts before arrival and ends after departure. With sufficient funds, the service debits the wallet, creates the reservation, generates the invoice with Apache PDFBox and the QR image with ZXing, and attempts to email both using Simple Java Mail.

### Java packages

Package names below are relative to [co.edu.uniquindio.empresaalojamiento](src/main/java/co/edu/uniquindio/empresaalojamiento).

| Package | Responsibility |
| --- | --- |
| `controladores` | JavaFX event handlers, screen navigation, and presentation of service results. |
| `servicios`, `servicios.interfaces` | The application service contract and rules for users, properties, rooms, offers, bookings, reviews, and notifications. |
| `modelo.entidades`, `modelo.enums`, `modelo.vo` | Domain entities such as bookings and invoices, enumerations such as cities and roles, and the notification value object. |
| `repositorios`, `repositorios.interfaces` | Collection access and persistence contracts. Six repositories load and save serialized lists. |
| `filtros`, `factory` | Search criteria and their composition, plus a factory that constructs each supported property type. |
| `singleton` | The active session and the property, room, or offer selected across screens. |
| `utilidades`, `conexion` | File paths, serialization, email, PDF, and QR helpers. `conexion` contains the JDBC connection helper for MySQL. |

### Repository layout

```text
src/main/java/         Application source and Java module descriptor
src/main/resources/    FXML views, icons, and font
src/test/java/         JUnit service tests
data/                  Sample accounts, properties, rooms, offers, bookings, and reviews
imagenes/              Property and room photos
facturas/              PDF invoices
imagenesQr/            Generated QR images
pom.xml                Dependencies and build configuration
.mvn/, mvnw, mvnw.cmd  Maven Wrapper
```

## Demo data and external services

- **Local storage.** Repositories load their lists from `data/` at startup. On normal shutdown, the application writes changes back to those files. In-app notifications last for the current session. To keep a repeatable demo, make a copy of `data/` before experimenting. Running `ControladorPrincipal.cargarData()` against an already populated catalog can create duplicate records.
- **Email and invoices.** Account activation, password recovery, and booking emails depend on the SMTP settings in `Utilidades.java`. The QR image encodes a fixed directory on the original development machine. On another computer, open the PDF in `facturas/` or use the email attachment.

## Tests

Run the test command above against a checkout with the original demo data. The suite creates its own example records alongside the loaded catalog, and some assertions depend on the resulting counts and ordering. On Windows with JDK 21, the welcome window opened and all 11 service tests passed with the bundled data.
