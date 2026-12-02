# 📚 Book Shop Management System

**A Java desktop point-of-sale (POS) and back-office system for bookshops.** It covers day-to-day operations end to end: sales, stock, purchasing, suppliers, customer loyalty and reporting, across multiple branches.

## ✨ Features

- **Sales & billing:** sales orders, quotations, barcode generation and multiple payment methods
- **Inventory:** products by brand, category and sub-category, plus stock tracking
- **Purchasing:** purchase orders, goods received notes (GRN), GRN return notes and supplier management
- **Customers & loyalty:** customer records, loyalty cards with card-number generation, manual point adjustments and discount types
- **Gift vouchers:** voucher groups and voucher-book code generation
- **Organisation:** company and branch registration, departments, employees and user roles
- **Reporting:** charts on the dashboard

## 🛠️ Tech stack

| Layer | Technology |
|---|---|
| Language | Java |
| UI | Java Swing with custom components, MigLayout, JCalendar, Timing Framework |
| Database | MySQL (JDBC, MySQL Connector/J 8) |
| Build / IDE | Apache Ant, NetBeans GUI Builder |

## 🏗️ Project structure

```
src/bookshop/
├── main/        # Application entry point
├── frame/       # Main application window
├── form/        # Screens: Home, Stock, PO, GRN, SO, Quotation, Customer, LoyaltyCustomer, Employee...
├── component/   # Reusable UI components
├── swing/       # Custom Swing widgets
├── chart/       # Charts for the dashboard
├── database/    # MySQL connection
├── model/       # Data models
├── event/       # UI event handling
└── icon/        # Icons and images
```

## 🚀 Getting started

1. Install a **JDK**, **NetBeans** and **MySQL**.
2. Create the `bookshop` database in MySQL and set the `BOOKSHOP_DB_USER`, `BOOKSHOP_DB_PASSWORD` and (optionally) `BOOKSHOP_DB_NAME` environment variables. Credentials are never stored in the code.
3. Open the project in NetBeans and add the libraries: MySQL Connector/J, MigLayout, JCalendar and Timing Framework.
4. Build and run the project from NetBeans.

## 📄 License

Released under the [MIT License](LICENSE).
