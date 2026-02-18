# Postman Testing Guide for Product API

## Base URL
```
http://localhost:8080/api/products
```

## API Endpoints

### 1. Add New Product
- **Method:** POST
- **URL:** `http://localhost:8080/api/products/addProduct`
- **Headers:** 
  - Content-Type: application/json
- **Body (raw JSON):**
```json
{
  "name": "Gaming Mouse",
  "description": "RGB gaming mouse with 7 buttons",
  "price": 45.99,
  "category": "Accessories",
  "stockQuantity": 150,
  "brand": "Logitech"
}
```

### 2. Get All Products
- **Method:** GET
- **URL:** `http://localhost:8080/api/products`

### 3. Get Product by ID
- **Method:** GET
- **URL:** `http://localhost:8080/api/products/1`

### 4. Update Product
- **Method:** PUT
- **URL:** `http://localhost:8080/api/products/1`
- **Headers:** 
  - Content-Type: application/json
- **Body (raw JSON):**
```json
{
  "name": "Updated Laptop",
  "description": "Updated description",
  "price": 1500.00,
  "category": "Electronics",
  "stockQuantity": 40,
  "brand": "Dell"
}
```

### 5. Delete Product
- **Method:** DELETE
- **URL:** `http://localhost:8080/api/products/1`

### 6. Search by Category
- **Method:** GET
- **URL:** `http://localhost:8080/api/products/search`
- **Headers:** 
  - Content-Type: application/json
- **Body (raw JSON):**
```json
"Electronics"
```

## Initial Test Data
The application will automatically create 3 products on startup:
1. Laptop - Dell - $1200.00
2. Smartphone - Samsung - $800.00
3. Headphones - Sony - $150.00

## Steps to Test
1. Create the database: `CREATE DATABASE ecommerce_db;`
2. Run the application
3. Open Postman
4. Test GET all products first to see initial data
5. Test other endpoints as needed
