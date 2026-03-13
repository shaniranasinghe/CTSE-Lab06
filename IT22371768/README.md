# Microservices Kafka KRaft Lab

## Project Overview
This lab project demonstrates a simple event-driven microservices system built with Spring Boot, Spring Cloud Gateway, and Apache Kafka running in KRaft mode.

The flow is:
1. A client sends `POST /orders` to the API Gateway on port `8080`
2. The gateway forwards the request to `order-service` on port `8081`
3. `order-service` stores the order in memory and publishes an `OrderCreated` event to Kafka topic `order-topic`
4. `inventory-service` consumes the event and logs a stock update
5. `billing-service` consumes the event and logs invoice generation

## Architecture Summary
- `api-gateway` routes incoming API requests
- `order-service` handles REST order creation and Kafka publishing
- `inventory-service` listens to Kafka and simulates stock handling
- `billing-service` listens to Kafka and simulates billing
- Kafka runs in Docker Compose using single-node KRaft mode

## Folder Structure
```text
microservices-kafka-kraft-lab/
  api-gateway/
  order-service/
  inventory-service/
  billing-service/
  .mvn/
  docker-compose.yml
  pom.xml
  mvnw
  mvnw.cmd
  README.md
  .gitignore
```

## Technologies Used
- Java 17
- Maven Wrapper
- Spring Boot 3.3.8
- Spring Cloud Gateway
- Spring for Apache Kafka
- Docker Compose
- Apache Kafka in KRaft mode

## How to Run Kafka
From the project root:

```powershell
docker compose up -d
docker compose ps
```

Expected result:
- A container named `kafka-kraft` is running
- Port `9092` is exposed

To stop Kafka:

```powershell
docker compose down
```

## How to Run Each Service
Open a separate terminal for each service and run these commands from the project root.

### 1. Run API Gateway
```powershell
cd .\api-gateway
..\mvnw.cmd spring-boot:run
```

Expected result:
- App starts on `http://localhost:8080`

### 2. Run Order Service
```powershell
cd .\order-service
..\mvnw.cmd spring-boot:run
```

Expected result:
- App starts on `http://localhost:8081`
- Creates topic `order-topic` when Kafka is available

### 3. Run Inventory Service
```powershell
cd .\inventory-service
..\mvnw.cmd spring-boot:run
```

Expected result:
- App starts on `http://localhost:8082`

### 4. Run Billing Service
```powershell
cd .\billing-service
..\mvnw.cmd spring-boot:run
```

Expected result:
- App starts on `http://localhost:8083`

## Build the Whole Project
From the project root:

```powershell
.\mvnw.cmd clean test
```

Expected result:
- All four modules compile
- Tests pass

## Test with Postman
### Request
- Method: `POST`
- URL: `http://localhost:8080/orders`
- Headers: `Content-Type: application/json`
- Body:

```json
{
  "orderId": "ORD-1001",
  "item": "Laptop",
  "quantity": 1
}
```

### Expected Response
```text
Order Created & Event Published
```

## Test with curl
```powershell
curl -X POST http://localhost:8080/orders `
  -H "Content-Type: application/json" `
  -d "{\"orderId\":\"ORD-1001\",\"item\":\"Laptop\",\"quantity\":1}"
```

Expected result:
- A success message is returned
- Logs appear in all three backend services

## Test with PowerShell
```powershell
Invoke-RestMethod -Method Post `
  -Uri "http://localhost:8080/orders" `
  -ContentType "application/json" `
  -Body '{"orderId":"ORD-1001","item":"Laptop","quantity":1}'
```

Expected result:
- Response: `Order Created & Event Published`

## Health Check Endpoints
```powershell
curl http://localhost:8082/health
curl http://localhost:8083/health
```

Expected result:
- Each service returns a simple UP status message

## Expected Logs / Output
### Order Service
Expected examples:
```text
Received order request: orderId=ORD-1001, item=Laptop, quantity=1
Order saved in memory: orderId=ORD-1001
Published OrderCreated event to topic order-topic: orderId=ORD-1001
```

### Inventory Service
Expected example:
```text
Inventory updated for item Laptop with quantity 1 for order ORD-1001
```

### Billing Service
Expected example:
```text
Invoice generated for order ORD-1001, item Laptop, quantity 1
```

## Postman-Compatible Test Body
```json
{
  "orderId": "ORD-1001",
  "item": "Laptop",
  "quantity": 1
}
```

## GitHub Submission Notes
This project is designed for a standalone nested Git repository inside the lab folder.

Initialize and commit from the project root:

```powershell
git init
git add .
git commit -m "Complete microservices Kafka KRaft lab"
```

Add your GitHub remote:

```powershell
git remote add origin <YOUR_GITHUB_REPO_URL>
git branch -M main
git push -u origin main
```

## Screenshots Checklist for Lab Report
- Kafka container running in Docker
- API Gateway running on port `8080`
- Order service log showing event published
- Inventory service log showing consume message
- Billing service log showing consume message
- Postman request and response

## Troubleshooting
- If Kafka starts slowly, wait a few seconds before starting the services
- If a consumer starts before the topic exists, it will keep retrying until the topic becomes available
- If port `9092`, `8080`, `8081`, `8082`, or `8083` is already in use, stop the conflicting process and try again
"# CTSE-Lab-06" 
