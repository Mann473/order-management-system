# order-management-system

A backend REST API for managing retail orders, built with Spring Boot and MySQL. Models real-world order workflows — customers place orders, each order contains items, and orders move through a status lifecycle from placement to delivery.

## Stack

- Java 21
- Spring Boot
- Hibernate / Spring Data JPA
- MySQL
- Maven
- JUnit 5 + Mockito

## Data Model

```
Customer → Orders (one-to-many)
Order → OrderItems (one-to-many)
OrderItem → Product (many-to-one)
```

## Running locally

You'll need Java 21+ and MySQL installed.

```bash
git clone https://github.com/Mann473/order-management-system.git
cd order-management-system
```

Create the database:

```sql
CREATE DATABASE order_db;
```

Update credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/order_db
spring.datasource.username=root
spring.datasource.password=your_password
```

Then run:

```bash
./mvnw spring-boot:run
```

App runs on `http://localhost:8080`

## Endpoints

**Customers**
```
GET     /api/customers          get all customers
GET     /api/customers/{id}     get by id
POST    /api/customers          create a customer
PUT     /api/customers/{id}     update a customer
DELETE  /api/customers/{id}     delete a customer
```

**Products**
```
GET     /api/products           get all products
GET     /api/products/{id}      get by id
POST    /api/products           create a product
DELETE  /api/products/{id}      delete a product
```

**Orders**
```
GET     /api/orders                         get all orders
GET     /api/orders/{id}                    get by id
GET     /api/orders/customer/{customerId}   get orders by customer
GET     /api/orders/status/{status}         get orders by status
POST    /api/orders/customer/{customerId}   place an order
PATCH   /api/orders/{id}/status             update order status
```

**Order status flow:** `PENDING → CONFIRMED → SHIPPED → DELIVERED → CANCELLED`

## Example

Create a customer, add a product, then place an order:

```json
POST /api/orders/customer/1
[
  {
    "product": { "id": 1 },
    "quantity": 2
  }
]
```

Response includes order id, status, createdAt, and full item details with price captured at time of purchase.

## Tests

```bash
./mvnw test
```

## Author

Mann Patel | [LinkedIn](https://linkedin.com/in/mann473) · [GitHub](https://github.com/Mann473)
