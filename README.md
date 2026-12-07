# Logistics Management System (LMS)

A console-based logistics management system in **Java** with a **MySQL** database. Customers book and track deliveries, and admins manage vehicles, drivers and the delivery queue. It also includes hand-written queue and linked-list data structures used for scheduling orders.

## Features

### Customer
- Register and log in
- **Book a delivery**: choose vehicle type (Truck / Car / Tempo) and delivery type (Express / Normal)
- Pay by **credit card** or **UPI**
- Get an invoice for the booking (written to `invoice.txt`)
- View, cancel and **track** bookings
- Update personal details (e.g. mobile number)

### Admin
- **Manage vehicles**: add, delete, view, assign a vehicle to a driver
- **Manage drivers**: add, delete, view
- View customers
- **Manage deliveries**: assign deliveries from the **normal** or **express** queue, view pending and all deliveries
- View reports
- Manage admin accounts (add, remove, update password)

## Concepts used

- Object-oriented design: a `Payment` interface implemented by `CardPayment` and `UpiPayment`
- Custom data structures: `CustomQueue` (normal and express order queues) and `CustomLinkedList`
- JDBC with MySQL
- Input validation and colored console output (ANSI colors)

## Project structure

```
src/Logistics/
  Main.java              Entry point and main menu
  admin.java             Admin menus: vehicles, drivers, deliveries, reports
  user.java              Customer menus: booking, payment, tracking
  userRegistration.java  Sign-up and validation
  Payment.java, CardPayment.java, UpiPayment.java
  ds.java, linkedList.java   Custom queue and linked list
  DBConnection.java      MySQL connection settings
  AnsiColors.java        Console colors
```

## Getting started

### Prerequisites
- JDK 17+
- MySQL Server
- [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) on the classpath

### Setup

1. Create a MySQL database named `project`. The app uses the tables `user`, `admin`, `vehicle`, `driver` and `booking`.
2. Set your MySQL username and password in `src/Logistics/DBConnection.java`.
3. Open the project in IntelliJ IDEA (the `.idea` config is included), add Connector/J as a library, and run `Logistics.Main`.

Or from the command line:

```bash
javac -cp mysql-connector-j.jar -d out src/Logistics/*.java
java -cp "out;mysql-connector-j.jar" Logistics.Main     # use ":" instead of ";" on macOS/Linux
```

## Planned improvements

See [`src/Logistics/ReadMe`](src/Logistics/ReadMe) for the to-do list (per-booking invoice files, input validation fixes, naming cleanups).
