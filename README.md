# 🏦 Online Banking System (OBS) 🚀

A **Spring Boot + JPA + MySQL** based Online Banking System that enables users to **register**, **check balance**, **deposit**, **withdraw**, **transfer money**, and **view transaction history**.  
Includes full **validation**, **custom exceptions**, **DTO handling**, and **global exception management**.

---

## ✨ Features

### 👤 User Management
- 📝 Register new users
- 📋 Get all users
- 🔍 Get user by account number
- 💰 Check balance
- 🗑️ Delete user

### 💳 Transaction Management
- ➕ Deposit money
- ➖ Withdraw money
- 🔁 Transfer money between accounts
- 📜 View all transaction history
- 📑 View transaction history by account number

### 🛡️ Validation & Safety
- Checks for:
    - Invalid amount
    - Duplicate email
    - Age restrictions (18+)
    - Insufficient balance
    - Same sender & receiver in transfers
- Global Exception Handling
- Auto timestamps using `@PrePersist`

---

## 🧰 Tech Stack

- **Backend:** Spring Boot
- **Database:** MySQL / H2
- **ORM:** JPA / Hibernate
- **Validation:** Jakarta Bean Validation
- **Build Tool:** Maven
- **Exception Handling:** Global Exception Handler

---

## 📁 Project Structure

```
com.obs
├── controller
│   ├── TransactionController.java
│   └── UserController.java
├── dto
│   └── TransferRequest.java
├── enums
│   ├── ErrorMessage.java
│   ├── SuccessMessage.java
│   └── TransactionType.java
├── exception
│   ├── GlobalExceptionHandler.java
│   ├── InvalidAmountException.java
│   ├── UserNotFoundException.java
│   ├── EmailAlreadyExistsException.java
│   ├── InsufficientBalanceException.java
│   ├── InvalidTransferException.java
│   └── EmptyTransactionRecordsException.java
├── model
│   ├── Transaction.java
│   └── User.java
├── repository
│   ├── TransactionRepository.java
│   └── UserRepository.java
└── service
    ├── UserService.java
    ├── TransactionService.java
    └── implement
        ├── UserServiceImplement.java
        └── TransactionServiceImplement.java
```

---

## 🌐 API Endpoints

### 👤 User APIs → `/obs/users`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/register` | Register new user |
| GET | `/allUsers` | Fetch all users |
| GET | `/{accountNumber}` | Fetch user by account number |
| GET | `/balance/{accountNumber}` | Check balance |
| DELETE | `/{accountNumber}` | Delete user |

---

### 💳 Transaction APIs → `/obs/transactions`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/deposit/{accountNumber}/{amount}` | Deposit money |
| POST | `/withdraw` | Withdraw money |
| POST | `/transfer` | Transfer money |
| GET | `/allTransactions` | Get all transactions |
| GET | `/{accountNumber}` | Get transactions by account number |

---

## 🛠️ How to Run

### 1️⃣ Clone the project
```bash
git clone <repo-url>
cd online-banking-system
```

### 2️⃣ Configure Database (MySQL)
```
spring.datasource.url=jdbc:mysql://localhost:3306/obs_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3️⃣ Run the Application
```bash
./mvnw spring-boot:run
```

### 4️⃣ Access Backend API
```
http://localhost:8080/obs/
```

---

## 📦 Sample Payloads

### 🔁 Transfer Money
```json
{
  "senderAccountNumber": "ACC1001",
  "receiverAccountNumber": "ACC2001",
  "amount": 2500
}
```

### ➖ Withdraw Money
```json
{
  "accountNumber": "ACC1001",
  "amount": 1000
}
```

---

## ⚠️ Error Handling

- ❌ User does not exist
- ❌ Duplicate email
- ❌ Invalid deposit/withdraw amount
- ❌ Insufficient balance
- ❌ Empty transaction records
- ❌ Invalid transfer (sender == receiver)
- ❌ Validation errors with field-level messages

Centralized in: **GlobalExceptionHandler**

---

## 📝 License

This project is licensed under the **MIT License**.

---

## 👤 Author

**Jasphin Vijay J**  
📧 **jasphinvijayj@gmail.com**

