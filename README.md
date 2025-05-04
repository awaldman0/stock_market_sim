# Distributed Stock Market Trading System

A microservices-based stock market trading simulation system allowing players to create accounts, buy/sell stocks, and manage portfolios.

## Overview

This project implements a distributed system architecture using Spring Boot microservices to simulate a stock market trading environment. The system consists of four main services:

1. **Bank Service** - Manages player accounts and financial transactions
2. **Company Service** - Handles company information and share management
3. **Market Service** - Coordinates trading activities and market operations
4. **Player Service** - Manages player interactions and portfolio tracking

## System Architecture

```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│             │     │             │     │             │
│ Player      │────▶│ Market      │────▶│ Company     │
│ Service     │◀────│ Service     │◀────│ Service     │
│ (Port 8083) │     │ (Port 8082) │     │ (Port 8081) │
│             │     │             │     │             │
└─────┬───────┘     └─────┬───────┘     └─────────────┘
      │                   │
      │                   │
      ▼                   ▼
┌─────────────┐     ┌─────────────┐
│             │     │             │
│ Bank        │◀────│ Core        │
│ Service     │     │ Module      │
│ (Port 8080) │     │             │
│             │     │             │
└─────────────┘     └─────────────┘
```

## Prerequisites

- Java 21
- Maven
- Docker and Docker Compose

## Installation and Setup


### Build the application

```bash
mvn clean package
```

### Run with Docker Compose

```bash
docker-compose up --build
```

This will start all four services in Docker containers.

## Testing the Application

You can test the application using Postman or curl commands. Here's a sequence to test the complete workflow:

### 1. Create a Player

**POST** `http://localhost:8083/players`

Request Body:
```json
{
  "name": "Natanael Cano",
  "initialFunds": 10000.0
}
```

### 2. Create a Company

**POST** `http://localhost:8082/public-companies`

Request Body:
```json
{
  "name": "Rancho Humilde",
  "sharePrice": 100.0,
  "shareMultiplier": 1.2,
  "numShares": 1000
}
```

### 3. Buy Shares

**POST** `http://localhost:8083/players/{playerId}/buy`

Request Body:
```json
{
  "companyId": {companyId},
  "quantity": 10
}
```

### 4. Check Player Portfolio

**GET** `http://localhost:8083/players/{playerId}/portfolio`

### 5. Sell Shares

**POST** `http://localhost:8083/players/{playerId}/sell`

Request Body:
```json
{
  "companyId": {companyId},
  "quantity": 5
}
```

## API Documentation

### Bank Service (Port 8080)

- `GET /` - Health check
- `POST /accounts` - Create a new bank account
- `GET /accounts/{clientId}` - Get a specific bank account
- `DELETE /accounts/{clientId}` - Remove a bank account
- `POST /accounts/{clientId}/deposit` - Deposit funds into a bank account
- `POST /accounts/{clientId}/withdraw` - Withdraw funds from a bank account
- `GET /accounts/{clientId}/balance` - Get the balance of a bank account

### Company Service (Port 8081)

- `GET /` - Health check
- `GET /companies` - Get all companies
- `POST /companies` - Create a new company
- `GET /companies/{companyId}` - Get a specific company
- `POST /companies/{companyId}/buy` - Buy shares from a company
- `POST /companies/{companyId}/sell` - Sell shares back to a company

### Market Service (Port 8082)

- `GET /` - Health check
- `GET /companies` - Get all companies in the market
- `GET /company-dtos` - Get all companies as DTOs
- `POST /public-companies` - Add a public company to the market
- `GET /companies/{companyId}` - Get a specific company
- `DELETE /companies/{companyId}` - Remove a company from the market
- `POST /companies/{companyId}/buy` - Buy company shares
- `POST /companies/{companyId}/sell` - Sell company shares
- `GET /trades` - Get trade history

### Player Service (Port 8083)

- `GET /` - Health check
- `GET /players` - Get all players
- `POST /players` - Register a new player
- `GET /players/{playerId}` - Get a specific player
- `PUT /players/{playerId}` - Update player information
- `DELETE /players/{playerId}` - Remove a player
- `GET /players/{playerId}/portfolio` - Get a player's portfolio
- `GET /players/{playerId}/portfolio/value` - Get the total value of a player's portfolio
- `GET /players/{playerId}/assets` - Get a player's total assets
- `POST /players/{playerId}/buy` - Buy shares for a player
- `POST /players/{playerId}/sell` - Sell shares for a player



## Authors

- David Martinez ID: 25202624 Email: david.martinezmuraira@ucdconnect.ie
- Ethan Epperson ID: 25201495 Email: ethan.epperson@ucdconnect.ie
- Alex Waldman ID: 25204001 Email: alexander.waldman@ucdconnect.ie

## Report
[Link to Report](https://gitlab.com/ucd-cs-rem/comp30220-2025/ea-distributed/-/blob/main/FinalProjectReport.pdf)

## Video - Embedded in Report