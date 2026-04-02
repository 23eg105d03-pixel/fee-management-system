# 🎓 College Fee Management System

A full-featured Spring Boot web application for managing college fees.

## ✅ Features
- **Student Management**: Add, edit, view, search, and delete students
- **Fee Structures**: Define fee structures per course (tuition, exam, lab, library, sports, hostel, transport)
- **Fee Records**: Create and track fee records per student per semester
- **Payment Processing**: Record payments with multiple modes (Cash, Cheque, Online, UPI, NEFT, RTGS, Card)
- **Receipt Generation**: Print-ready fee receipts with receipt numbers
- **Dashboard**: Real-time stats — total students, collected fees, overdue records
- **Role-Based Access**: Admin and Accountant roles
- **Pre-loaded Demo Data**: 5 students, 3 fee structures, and sample payments

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Steps
```bash
cd fee-management-system
mvn spring-boot:run
```

Then open: **http://localhost:8080**

## 🔐 Login Credentials
| Role | Username | Password |
|------|----------|----------|
| Admin | `admin` | `admin123` |
| Accountant | `accountant` | `acc123` |

## 🛠️ Tech Stack
| Layer | Technology |
|-------|------------|
| Backend | Spring Boot 3.2, Spring MVC, Spring Security |
| Database | H2 In-Memory (auto-seeded) |
| ORM | Spring Data JPA / Hibernate |
| Frontend | Thymeleaf, Bootstrap 5, Font Awesome |
| Build | Maven |

## 📁 Project Structure
```
src/main/java/com/college/feemanagement/
├── FeeManagementApplication.java   # Main entry point
├── config/
│   ├── SecurityConfig.java         # Login/role security
│   └── DataInitializer.java        # Demo data seeder
├── model/
│   ├── Student.java
│   ├── FeeStructure.java
│   ├── FeeRecord.java
│   └── Payment.java
├── repository/                     # Spring Data JPA repos
├── service/
│   ├── StudentService.java
│   └── FeeService.java
└── controller/
    ├── DashboardController.java
    ├── StudentController.java
    └── FeeController.java
```

## 📊 Database
Uses H2 in-memory DB (resets on restart). To use MySQL, update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/feedb
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```
And add MySQL dependency to pom.xml.
