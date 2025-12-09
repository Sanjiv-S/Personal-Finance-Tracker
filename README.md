# 💰 Personal Finance Tracker — Java Spring Boot Web App

A full-stack personal finance dashboard built using **Java, Spring Boot, REST APIs**, and a clean **HTML + Chart.js** interface. The application enables users to track income, expenses, budgets, and recurring payments with real-time visual analytics.

---

## 🚀 Features

- 📈 Track **income & expenses** with category tags  
- 🧠 Automatic **weekly & monthly** spending reports  
- ⚠️ **Budget alerts** when spending exceeds limits  
- 🔄 Support for **recurring expenses** (rent, subscriptions, etc.)  
- 🎨 Real-time **category-wise charts** using Chart.js  
- 🌐 REST-based client-server communication (Fetch API + JSON)  
- 📱 Responsive single-page dashboard experience

---

## 🏗️ Architecture

| Layer | Technology | Purpose |
|------|------------|---------|
| Frontend | HTML, JavaScript (Fetch API), Chart.js | UI + charts + API calls |
| Backend | Java 8, Spring Boot | REST endpoints + business logic |
| Build Tool | Maven | Dependency & project management |

Business logic is structured using OOP principles inside `FinanceManager` with Java Time API for reporting accuracy.

---

## 📂 Project Structure

src/
└── main/
├── java/financeapp/
│ ├── core/
│ │ ├── Transaction.java
│ │ ├── FinanceManager.java
│ │ └── Category.java
│ └── web/
│ ├── FinanceController.java
│ └── FinanceApplication.java
└── resources/static/
└── index.html

yaml
Copy code

---

## 🧪 How to Run Locally

### Prerequisites
- Java 8+ installed
- Maven installed

### Commands
```bash
mvn clean install
mvn spring-boot:run
Then open the app in browser:

➡️ http://localhost:8080/

🔥 Future Enhancements
User authentication (Login System)

Database storage (MySQL/PostgreSQL)

Cloud hosting (Render / Railway)

Export reports as PDF/CSV

Visual trends over time (line charts)

✨ Screenshots (To Add)
Dashboard
Add your UI screenshot here

👨‍💻 Tech Stack
Java • Spring Boot • REST API • Chart.js • HTML • CSS • Maven

📌 About
This project was created for learning and portfolio development — demonstrating backend engineering, data visualization, and real-world finance logic in a complete web application.
