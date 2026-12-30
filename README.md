# 📦 Warehouse Stock Management REST API

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=25&pause=1000&color=F59E0B&center=true&vCenter=true&width=750&lines=Warehouse+Stock+Management;Manage+Inventory.+Control+Stock.;Built+with+Java+%26+Spring+Boot" alt="Animated Warehouse Management Title"/>
</p>

<p align="center">
  A RESTful backend application for managing warehouse stock records through structured CRUD operations.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk"/>
  <img src="https://img.shields.io/badge/Spring%20Boot-REST%20API-6DB33F?style=for-the-badge&logo=springboot"/>
  <img src="https://img.shields.io/badge/Inventory-Management-F59E0B?style=for-the-badge"/>
  <img src="https://img.shields.io/badge/HTTP-CRUD-blue?style=for-the-badge"/>
</p>

---

## 📌 Project Overview

The **Warehouse Stock Management REST API** is a backend application developed using Java and Spring Boot.

It provides RESTful endpoints to manage warehouse stock records, allowing users to add stock, retrieve inventory records, search for individual stock entries, update stock information, and delete records.

The project demonstrates practical backend development concepts, including RESTful API design, controller-service architecture, HTTP methods, and JSON-based communication.

## ✨ Implemented Features

- **Add Stock:** Create a new warehouse stock record.
- **Retrieve All Stocks:** Fetch all available stock records.
- **Find Stock by ID:** Retrieve a specific stock record using its ID.
- **Update Stock:** Modify an existing stock record.
- **Delete Stock:** Remove a stock record using its ID.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Web | REST API development |

*Additional technologies and dependencies will be documented after verifying the project configuration.*

## 🏗️ Application Architecture

```mermaid
flowchart TD
    A[Postman / API Client] --> B[WarehouseController]
    B --> C[WarehouseStockService]
    C --> D[Data Access Layer]
    D --> E[(Database)]
    E --> D
    D --> C
    C --> B
    B --> F[JSON Response]
```

## 🔗 API Documentation

**Base URL:** `http://localhost:8431/warehouse`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/warehouse` | Add stock |
| GET | `/warehouse` | Retrieve all stocks |
| GET | `/warehouse/getStockById/{id}` | Retrieve stock by ID |
| PUT | `/warehouse/updateStockById/{id}` | Update stock |
| DELETE | `/warehouse/deleteStockById/{id}` | Delete stock |

## ⚙️ Getting Started

### Prerequisites

- Java Development Kit
- Apache Maven
- IntelliJ IDEA or another Java IDE
- Postman
- Database configured for the application

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/seshadrinaidu/warehouse-stock-management.git
```

**2. Navigate to the project directory**

```bash
cd warehouse-stock-management
```

**3. Build the application**

```bash
mvn clean install
```

**4. Run the application**

```bash
mvn spring-boot:run
```

**5. Access the API**

```text
http://localhost:8431/warehouse
```

*Configure the required database connection before running the application.*

## 🧪 API Testing

Test the following operations using Postman:

1. Add a new warehouse stock record.
2. Retrieve all stock records.
3. Retrieve a stock record using its ID.
4. Update an existing stock record.
5. Delete a stock record.

## 🚀 Future Enhancements

- Product category management.
- Stock quantity monitoring.
- Low-stock alerts.
- Inventory transaction history.
- Supplier management.
- Stock-in and stock-out operations.
- Search and filtering by product.
- Pagination and sorting.
- Request validation and centralized exception handling.
- Swagger/OpenAPI documentation.

*These are proposed enhancements, not claims about currently implemented functionality.*

## 👨‍💻 Developer

**Seshadri Naidu**

Java Backend Developer | MCA Graduate

- GitHub: [@seshadrinaidu](https://github.com/seshadrinaidu)
- LinkedIn: [Seshadri Naidu](https://linkedin.com/in/seshadrinaidu/)

---

<p align="center">
  <i>Building reliable backend solutions with Java and Spring Boot. 🚀</i>
</p>
