# Hotel Management System

A desktop hotel management application written in Java Swing, backed by a MySQL database. Staff log in and work from a reception dashboard covering customers, rooms, employees, departments, drivers and pick-up service.

## Features

- **Login** checked against the `login` table in the database
- **Dashboard and reception menu** linking to every section
- **Customers** — add a new customer with an allocated room and deposit, view customer information, update check-in status and check out
- **Rooms** — add rooms, view availability, cleaning status, price and bed type, search rooms by bed type and update room status
- **Employees and managers** — add employee details and view employee and manager information
- **Departments** — view departments and their budgets
- **Drivers and pick-up service** — add drivers and view pick-up service details by car type

## Built with

- Java (Swing/AWT) for the desktop interface
- JDBC with the MySQL Connector/J driver
- MySQL for storage
- NetBeans project layout with an Ant `build.xml`

## Project structure

```text
Hotel/
├── build.xml
├── manifest.mf
├── nbproject/
└── src/
    ├── icons/                  Images used by the screens
    └── hotelmanagementsystem/
        ├── HotelManagementSystem.java   Entry screen
        ├── Login.java                   Login
        ├── Dashboard.java
        ├── Reception.java               Main menu
        ├── NewCustomer.java, CustomerInfo.java, CheckOut.java, UpdateCheck.java
        ├── AddRoom.java, Room.java, SearchRoom.java, UpdateRoom.java
        ├── AddEmployee.java, Employee.java, ManagerInfo.java, Department.java
        ├── AddDriver.java, PickUp.java
        └── conn.java                    Database connection
```

## Setup and run

1. Install a JDK and MySQL, and add the MySQL Connector/J driver to the project classpath.
2. Create a MySQL database named `hotelmanagementsystem` with the tables the screens query (including `login`, `customer`, `room`, `employee`, `manager`, `department` and `driver`). No SQL schema file is included in this repository, so the tables need to be created to match the queries in the source.
3. Set your own database username and password in `src/hotelmanagementsystem/conn.java`. The credentials currently in that file are hard-coded for local development — change them, and do not reuse them anywhere real.
4. Open the project in NetBeans and run it, or compile and run the entry class from the command line with the MySQL driver on the classpath:

```bash
javac -cp mysql-connector-j.jar -d build/classes src/hotelmanagementsystem/*.java
java -cp build/classes:mysql-connector-j.jar hotelmanagementsystem.HotelManagementSystem
```

## Author

Priyansh Liya — [Priyansh-0-1](https://github.com/Priyansh-0-1)
