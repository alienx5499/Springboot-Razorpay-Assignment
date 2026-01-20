# E-Commerce Backend API - Spring Boot Assignment

This is a minimal e-commerce backend API built with Spring Boot and MongoDB.

Payment is implemented using a mock gateway that triggers a webhook callback after a short delay (assignment-aligned webhook flow).

## Features
- Product management (create, list)
- Shopping cart (add items, view cart, clear cart)
- Order management (create from cart, view order)
- Payment initiation (mock gateway)
- Webhook handling for payment callbacks (mock)
- Order status updates after payment

## Tech stack
- Backend: Spring Boot 3.5.0
- Database: MongoDB
- Payment gateway: Mock gateway (webhook simulation)
- Language: Java 17

## Prerequisites
- Java 17 or higher
- MongoDB running on `localhost:27017`
- Maven (or use the included Maven wrapper)

## Setup instructions

### Clone the repository

```bash
git clone https://github.com/alienx5499/Springboot-Razorpay-Assignment.git
cd "Springboot-Razorpay-Assignment"
```

### Install dependencies

```bash
./mvnw clean install
```

### Start MongoDB

Homebrew:

```bash
brew services start mongodb-community
```

Or run directly:

```bash
mongod --dbpath /path/to/your/db
```

### Run the application

```bash
cd springboot-razorpay-assignment
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

Environment variables (optional):
- `SERVER_PORT` (default: 8080)
- `MONGO_URI` (default: `mongodb://localhost:27017/razorassign`)

## Testing with Postman

### Import
- Collection: `postman/springboot-razorpay-assignment.postman_collection.json`
- Environment: `postman/env/local.postman_environment.json` (select `local`)

### Recommended order
1. Products → Create product (saves `productId`)
2. Products → List products
3. Cart → Add to cart
4. Cart → Get cart
5. Orders → Create order from cart (saves `orderId`)
6. Orders → Get order (status `CREATED`)
7. Payments (Mock) → Create payment (status `PENDING`)
8. Wait ~3 seconds (mock webhook)
9. Orders → Get order (status `PAID`, payment `SUCCESS`)

## API endpoints

Base URL: `http://localhost:8080`

### 1) Product APIs

#### Create product

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Laptop",
    "description": "Gaming Laptop",
    "price": 50000.0,
    "stock": 10
  }'
```

#### Get all products

```bash
curl -X GET http://localhost:8080/api/products
```

### 2) Cart APIs

#### Add item to cart

```bash
curl -X POST http://localhost:8080/api/cart/add \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "user123",
    "productId": "YOUR_PRODUCT_ID",
    "quantity": 2
  }'
```

#### Get user's cart

```bash
curl -X GET "http://localhost:8080/api/cart/user123"
```

#### Clear user's cart

```bash
curl -X DELETE "http://localhost:8080/api/cart/user123/clear"
```

### 3) Order APIs

#### Create order from cart

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "user123"
  }'
```

#### Get order details

```bash
curl -X GET "http://localhost:8080/api/orders/YOUR_ORDER_ID"
```

### 4) Payment APIs (mock)

#### Create payment

```bash
curl -X POST http://localhost:8080/api/payments/create \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": "YOUR_ORDER_ID",
    "amount": 100000.0
  }'
```

### 5) Webhook (mock)

The mock gateway automatically calls the webhook after ~3 seconds.

#### Payment webhook (manual testing)

```bash
curl -X POST http://localhost:8080/api/webhooks/payment \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": "YOUR_ORDER_ID",
    "status": "SUCCESS",
    "paymentId": "pay_mock_example"
  }'
```

## Complete end-to-end testing flow (curl)

### Step 1: Create a product

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Gaming Laptop",
    "description": "High-performance gaming laptop",
    "price": 75000.0,
    "stock": 5
  }'
```

Copy the `id` from the response as `YOUR_PRODUCT_ID`.

### Step 2: Add item to cart

```bash
curl -X POST http://localhost:8080/api/cart/add \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "user123",
    "productId": "YOUR_PRODUCT_ID",
    "quantity": 1
  }'
```

### Step 3: Create order

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "user123"
  }'
```

Copy the `id` from the response as `YOUR_ORDER_ID`.

### Step 4: Create payment (mock)

```bash
curl -X POST http://localhost:8080/api/payments/create \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": "YOUR_ORDER_ID",
    "amount": 75000.0
  }'
```

### Step 5: Verify order status updated

Wait ~3 seconds, then:

```bash
curl -X GET "http://localhost:8080/api/orders/YOUR_ORDER_ID"
```

Expected:
- `status`: `PAID`
- `payment.status`: `SUCCESS`

## Database collections

MongoDB collections used:
- `users`
- `products`
- `cart_entries`
- `purchase_orders`
- `purchase_lines`
- `payments`

## Error handling

HTTP status codes:
- 200 / 201 - Success
- 400 - Bad request (validation or business rule failures)
- 404 - Not found
- 500 - Internal server error

## Notes
- Payment is implemented via a mock gateway + webhook simulation (not real Razorpay).
- Cart is cleared after order creation.
- Stock is decremented when orders are created.
