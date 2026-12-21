
# Product Management API

A Spring Boot REST API application for managing products, categories, users, inventory, shopping carts, customer addresses, and orders.

## Features

- User registration and role-based access control.
- Product and category management.
- Inventory management.
- Customer address management.
- Shopping cart operations.
- Order checkout and order management.
- HTTP Basic Authentication.
- Request validation and centralized exception handling.
- Swagger API documentation.

## Technology Stack

| Technology | Usage |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4.2.0 | Application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM implementation |
| PostgreSQL | Relational database |
| Spring Security | Authentication and authorization |
| Lombok | Reduces boilerplate code |
| ModelMapper | DTO and Entity mapping |
| Springdoc OpenAPI | Swagger documentation |
| Maven | Build and dependency management |

## Project Structure

```text
product-management/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/uf/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── dto/
│   │   │       ├── entity/
│   │   │       ├── exception/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       ├── serviceimpl/
│   │   │       └── util/
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## Project Setup

### Prerequisites

Make sure the following are installed:

- Java 21
- PostgreSQL
- Git
- IntelliJ IDEA or Eclipse (optional)

### 1. Clone Repository

```bash
git clone https://github.com/Yuvraj-Bhailot/Product-Management.git
cd Product-Management/product-management
```

### 2. Create PostgreSQL Database

Open PostgreSQL or pgAdmin and execute:

```sql
CREATE DATABASE product_management;
```

### 3. Configure Database

Update the database environment variables.

The `application.properties` file uses:

```properties
spring.application.name=product-management

spring.datasource.url=${dburl}
spring.datasource.username=${user}
spring.datasource.password=${password}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

Set the environment variables before running the application.

**Windows PowerShell:**

```powershell
$env:dburl="jdbc:postgresql://localhost:5432/product_management"
$env:user="postgres"
$env:password="YOUR_POSTGRES_PASSWORD"
```

**Linux / macOS:**

```bash
export dburl="jdbc:postgresql://localhost:5432/product_management"
export user="postgres"
export password="YOUR_POSTGRES_PASSWORD"
```

Replace the username and password with your PostgreSQL credentials.

### 4. Run the Application

From the directory containing `pom.xml`:

**Windows:**

```bash
.\mvnw.cmd clean spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw clean spring-boot:run
```

Alternatively, build and run the JAR:

```bash
./mvnw clean package
java -jar target/product-management-0.0.1-SNAPSHOT.jar
```

The application runs on port `8080` by default.

### 5. Open Swagger UI

Once the application starts successfully, open:

**http://localhost:8080/swagger-ui/index.html**

Swagger UI allows you to:

- View all available APIs.
- Understand request and response structures.
- Provide authentication credentials.
- Execute API requests directly from the browser.

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

---

## Database Schema

The application uses PostgreSQL with Spring Data JPA and Hibernate.

Hibernate automatically creates or updates the database schema based on entity mappings because:

```properties
spring.jpa.hibernate.ddl-auto=update
```

### Database Tables

| Table | Primary Key | Description |
|---|---|---|
| users | user_id | Stores user information and roles |
| categories | category_id | Stores product categories |
| products | product_id | Stores product details |
| inventory | inventory_id | Stores product stock |
| address | address_id | Stores customer addresses |
| cart | cart_id | Stores customer carts |
| cart_items | cart_item_id | Stores products added to carts |
| orders | order_id | Stores customer orders |
| order_items | order_item_id | Stores individual order products |

### Entity Relationships

1. One category can contain multiple products.
2. Each product belongs to one category.
3. Each product has one inventory record.
4. One user can have multiple addresses.
5. One user can have one shopping cart.
6. One cart can contain multiple cart items.
7. One user can place multiple orders.
8. One order can contain multiple order items.
9. Each order is associated with an address.

---

## API Endpoints

Base URL:

```text
http://localhost:8080
```

### 1. User APIs

| HTTP Method | Endpoint | Access |
|---|---|---|
| POST | `/registerUser` | Public |
| POST | `/saveUser` | SUPER_ADMIN |
| GET | `/findAllUser` | SUPER_ADMIN |
| GET | `/findAllRole` | SUPER_ADMIN |
| PUT | `/updateUserStatus` | SUPER_ADMIN |
| PUT | `/assignRole` | SUPER_ADMIN |

### 2. Category APIs

| HTTP Method | Endpoint | Access |
|---|---|---|
| POST | `/saveCategory` | SUPER_ADMIN |
| PUT | `/updateCategory` | SUPER_ADMIN |
| DELETE | `/deleteCategory` | SUPER_ADMIN |
| GET | `/findAllCategory` | Authenticated |

### 3. Product APIs

| HTTP Method | Endpoint | Access |
|---|---|---|
| POST | `/saveProduct` | ADMIN, SUPER_ADMIN |
| PUT | `/updateProduct` | ADMIN, SUPER_ADMIN |
| GET | `/findAllProduct` | ADMIN, SUPER_ADMIN |
| GET | `/findProductByCategory` | Authenticated |
| PUT | `/updateProductStatus` | ADMIN, SUPER_ADMIN |

### 4. Inventory APIs

| HTTP Method | Endpoint | Access |
|---|---|---|
| PUT | `/updateInventory` | ADMIN, SUPER_ADMIN |

### 5. Address APIs

| HTTP Method | Endpoint | Access |
|---|---|---|
| POST | `/saveAddress` | USER |
| GET | `/findAllAddress` | USER |

### 6. Cart APIs

| HTTP Method | Endpoint | Access |
|---|---|---|
| POST | `/addToCart` | USER |
| PUT | `/updateCartItem` | USER |
| DELETE | `/removeCartItem` | USER |
| GET | `/findCart` | USER |

### 7. Order APIs

| HTTP Method | Endpoint | Access |
|---|---|---|
| POST | `/checkout` | USER |
| GET | `/findAllOrder` | SUPER_ADMIN |

---

## Sample API Requests

### 1. Register User

**POST** `/registerUser`

Request Body:

```json
{
  "userName": "Demo Customer",
  "email": "customer@example.com",
  "password": "Customer123"
}
```

This endpoint is publicly accessible and registers a user with the USER role.

### 2. Create Category

**POST** `/saveCategory`

Requires SUPER_ADMIN authentication.

Request Body:

```json
{
  "categoryName": "Electronics"
}
```

### 3. Create Product

**POST** `/saveProduct`

Requires ADMIN or SUPER_ADMIN authentication.

Request Body:

```json
{
  "productName": "Wireless Mouse",
  "description": "Wireless optical mouse",
  "price": 799.00,
  "categoryId": 1,
  "quantity": 25
}
```

The quantity represents the initial inventory stock.

### 4. Save Address

**POST** `/saveAddress`

Requires USER authentication.

Request Body:

```json
{
  "houseNumber": 12,
  "area": "Andheri East",
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "pincode": 400069
}
```

### 5. Add Product to Cart

**POST** `/addToCart`

Requires USER authentication.

Request Body:

```json
{
  "productId": "REPLACE_WITH_PRODUCT_UUID",
  "quantity": 2
}
```

Replace the product UUID with the actual ID returned by the product creation API.

### 6. Fetch Cart

**GET** `/findCart`

Returns the logged-in user's cart and cart items.

### 7. Checkout

**POST** `/checkout?addressId=1`

Requires USER authentication.

Replace the address ID with the actual address ID returned when saving the address.

This operation:

- Validates the cart.
- Checks product availability.
- Checks inventory quantity.
- Updates inventory.
- Creates an order.
- Creates order items.
- Clears the cart.

### 8. Fetch Products by Category

**GET** `/findProductByCategory?categoryId=1`

Returns enabled products belonging to the specified category.

---

## Swagger Documentation

After successfully running the application, access the API documentation:

**http://localhost:8080/swagger-ui/index.html**

Use Swagger UI to explore and test all available REST APIs.

---

## Author

**Yuvraj Bhailot**

GitHub Repository:

https://github.com/Yuvraj-Bhailot/Product-Management
