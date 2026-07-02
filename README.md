# TechHub PC Parts Shop - Inventory Management System

A comprehensive Spring Boot web application for managing inventory of PC parts and built computers. This application provides a full-featured inventory management system with validation, search capabilities, and purchase functionality.

## 🚀 Features

### Core Functionality
- **Parts Management**: Add, update, delete, and search PC parts
  - **Inhouse Parts**: Track parts manufactured in-house with unique part IDs
  - **Outsourced Parts**: Manage parts from external suppliers with company names
- **Product Management**: Create and manage built PCs/products
  - Associate multiple parts to products
  - Track product inventory separately from parts
- **Inventory Tracking**: 
  - Min/Max inventory levels with automatic validation
  - Low stock alerts when inventory falls below minimum
  - Prevents inventory from exceeding maximum levels
- **Purchase System**: 
  - "Buy Now" functionality to purchase products
  - Real-time inventory decrement
  - Purchase confirmation and error handling
- **Search & Filter**: Search functionality for both parts and products
- **About Page**: Company information and navigation

### Technical Features
- **Spring Boot 2.6.6** with Spring MVC
- **H2 In-Memory Database** for easy development and testing
- **Thymeleaf** templating engine for dynamic HTML
- **Bootstrap 5** for responsive, modern UI
- **JPA/Hibernate** for database operations
- **Input Validation** with comprehensive error handling
- **RESTful Controllers** following Spring MVC patterns
- **Service Layer Architecture** for clean separation of concerns

## 🛠️ Tech Stack

- **Backend**: Java 17, Spring Boot 2.6.6
- **Frontend**: Thymeleaf, Bootstrap 5, HTML5, CSS3
- **Database**: H2 Database (in-memory)
- **Build Tool**: Maven
- **Testing**: JUnit
- **Other**: Lombok, Spring Data JPA, Spring Validation

## 📋 Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK) 17** or higher
- **Maven 3.6+** (or use the included Maven wrapper)
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code recommended)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/engr-muhammad-mansoor/computer-store.git
cd computer-store
```

### 2. Build the Project

Using Maven wrapper (included):

**Windows:**
```bash
mvnw.cmd clean install
```

**Linux/Mac:**
```bash
./mvnw clean install
```

Or using Maven directly:
```bash
mvn clean install
```

### 3. Run the Application

**Windows:**
```bash
mvnw.cmd spring-boot:run
```

**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

Or using Maven:
```bash
mvn spring-boot:run
```

### 4. Access the Application

Once the application starts, you can access it at:

- **Main Application**: http://localhost:8080/mainscreen
- **H2 Console** (for database access): http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: (leave empty)

## 📁 Project Structure

```
computer-store/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/demo/
│   │   │       ├── bootstrap/          # Data initialization
│   │   │       ├── controllers/        # MVC Controllers
│   │   │       ├── domain/             # Entity models (Part, Product)
│   │   │       ├── repositories/       # JPA Repositories
│   │   │       ├── service/            # Business logic layer
│   │   │       └── validators/         # Custom validators
│   │   └── resources/
│   │       ├── application.properties   # Configuration
│   │       ├── static/                 # CSS, JS, static files
│   │       └── templates/              # Thymeleaf templates
│   └── test/                           # Unit tests
├── pom.xml                             # Maven configuration
└── README.md                           # This file
```

## 🎯 Key Components

### Domain Models
- **Part** (Abstract): Base class for all parts with inventory, price, min/max levels
- **InhousePart**: Parts manufactured in-house
- **OutsourcedPart**: Parts from external suppliers
- **Product**: Built PCs/products composed of multiple parts

### Controllers
- `MainScreenControllerr`: Main page displaying parts and products
- `AddInhousePartController`: Add/manage inhouse parts
- `AddOutsourcedPartController`: Add/manage outsourced parts
- `AddProductController`: Create and manage products
- `BuyProductController`: Handle product purchases
- `AboutPageController`: About page navigation

### Services
- Service layer implementation for business logic separation
- Handles CRUD operations and complex business rules

### Validators
- `ValidDeletePart`: Ensures parts aren't deleted when used in products
- `ValidEnufParts`: Validates sufficient parts for products
- `ValidProductPrice`: Ensures product prices are logical
- Inventory min/max validation

## 🔧 Configuration

The application uses `application.properties` for configuration. Key settings:

- **Database**: H2 in-memory database (configurable to MySQL/PostgreSQL)
- **Port**: Default 8080 (uncomment `server.port` in properties to change)
- **H2 Console**: Enabled for database inspection

To switch to a persistent database (MySQL/PostgreSQL), update the `application.properties` file with your database credentials.

## 📝 Sample Data

The application automatically initializes with sample data on first run:
- 5+ sample parts (CPU, Motherboard, Memory, Storage, Power Supply, Keyboard)
- 5 sample products (Computer, Laptop, MacBook, iMac, All in One)

Sample data is only added when the database is empty.

## 🧪 Testing

Run unit tests using Maven:

```bash
mvn test
```

The project includes tests for:
- Domain models (Part, Product, InhousePart, OutsourcedPart)
- Repository layer
- Service layer
- Inventory validation

## 🌟 Key Features in Detail

### Inventory Validation
- **Min/Max Levels**: Parts track minimum and maximum inventory levels
- **Automatic Validation**: System prevents inventory from going below minimum or above maximum
- **Low Stock Alerts**: Warnings displayed when inventory is below minimum
- **Product Validation**: Prevents product creation/updates that would violate part inventory constraints

### Buy Now Feature
- One-click purchase functionality
- Decrements product inventory without affecting part inventory
- Displays success/failure messages
- Prevents purchase when product is out of stock

### Search Functionality
- Real-time search for parts by keyword
- Real-time search for products by keyword
- Separate search filters for parts and products

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is open source and available for educational and portfolio purposes.

## 👨‍💻 Author

Built as part of a portfolio project demonstrating Spring Boot, Java, and full-stack web development skills.

## 🔮 Future Enhancements

Potential improvements for the application:
- User authentication and authorization
- Order management system
- Reporting and analytics
- Email notifications for low stock
- Export/import functionality
- REST API endpoints
- Docker containerization
- CI/CD pipeline setup

## 📞 Support

For issues, questions, or suggestions, please open an issue on the GitHub repository.

---

**Note**: This application uses H2 in-memory database by default. Data will be lost on application restart. To persist data, configure a MySQL or PostgreSQL database in `application.properties`.
