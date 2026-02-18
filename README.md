# RESTful API Assignment - E-commerce Product Management

Spring Boot REST API for managing e-commerce products with PostgreSQL database.

## Features
- CRUD operations for products
- Search by category, brand, and price range
- Automatic sample data initialization
- PostgreSQL database integration

## Technologies
- Java 17
- Spring Boot 4.0.2
- Spring Data JPA
- PostgreSQL
- Maven

## Setup

### Prerequisites
- Java 17+
- PostgreSQL
- Maven

### Database Setup
1. Create PostgreSQL database:
```sql
CREATE DATABASE ecommerce_db;
```

2. Configure database credentials:
   - Copy `application.properties.example` to `application.properties`
   - Update username and password

### Run Application
```bash
mvn spring-boot:run
```

Application runs on: `http://localhost:8080`

## API Endpoints

### Products
- `POST /api/products/addProduct` - Add new product
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Search
- `GET /api/products/search` - Search by category (body: "Electronics")
- `GET /api/products/brand/{brand}` - Find by brand
- `GET /api/products/price/less/{price}` - Find products less than price
- `GET /api/products/price/between/{min}/{max}` - Find products in price range

## Testing
See `POSTMAN_GUIDE.md` for detailed Postman testing instructions.
