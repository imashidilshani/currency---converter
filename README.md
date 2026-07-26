# 💱 Currency Converter Web Application

A full-stack **Currency Converter Web Application** built using **Spring Boot** for the backend and **HTML, CSS, and JavaScript** for the frontend. The application converts currencies using real-time exchange rates, stores conversion history in **MongoDB**, and is fully containerized using **Docker** and **Docker Compose**.

---

## 🚀 Tech Stack

### Backend
- Java
- Spring Boot
- Maven

### Frontend
- HTML5
- CSS3
- JavaScript (Vanilla)

### Database
- MongoDB

### DevOps
- Docker
- Docker Compose

### Version Control
- Git
- GitHub

---

# ✨ Features

- 💱 Real-time currency conversion
- 📜 Save conversion history
- 🔍 Filter history by currency pair
- 🌐 RESTful API
- 📱 Responsive user interface
- 🐳 Dockerized application
- ⚡ Fast and lightweight frontend using Nginx

---

# 📂 Project Structure

```text
SOC_2-Currencyconv/
│
├── currencyconverter/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   ├── resources/
│   │   │   └── static/
│   │   │       ├── index.html
│   │   │       ├── style.css
│   │   │       └── script.js
│   │
│   ├── Dockerfile
│   ├── pom.xml
│   └── mvnw
│
├── docker-compose.yml
├── README.md
└── .gitignore
```

---

# ⚙️ Prerequisites

Before running the project, install:

- Java 17+
- Maven
- Docker Desktop
- Git

---

# ▶️ Running the Project

## Option 1 – Run with Maven

Navigate to the backend project.

```bash
cd currencyconverter
```

Run the application.

### Windows

```bash
mvnw spring-boot:run
```

### Linux / macOS

```bash
./mvnw spring-boot:run
```

Open your browser:

```
http://localhost:8080
```

---

## Option 2 – Run with Docker

From the project root directory run:

```bash
docker compose up --build
```

To stop the containers:

```bash
docker compose down
```

---

# 🌐 Application URLs

| Service | URL |
|---------|-----|
| Frontend | http://localhost |
| Backend API | http://localhost:8083 |
| MongoDB | mongodb://localhost:27017 |

---

# 🔗 REST API Endpoints

### Base URL

```
http://localhost:8083/api/currency
```

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/convert` | Convert currency |
| GET | `/history` | Retrieve all conversion history |
| GET | `/history/filter` | Filter conversion history |

---

## 1️⃣ Convert Currency

Converts an amount from one currency to another and saves the transaction.

### Endpoint

```http
POST /api/currency/convert
```

### Parameters

| Parameter | Type |
|-----------|------|
| amount | double |
| from | String |
| to | String |

### Example Request

```http
POST http://localhost:8083/api/currency/convert?amount=100&from=USD&to=EUR
```

---

## 2️⃣ Get Conversion History

Returns all saved currency conversions.

### Endpoint

```http
GET http://localhost:8083/api/currency/history
```

---

## 3️⃣ Filter Conversion History

Returns conversion history for a selected currency pair.

### Endpoint

```http
GET http://localhost:8083/api/currency/history/filter?from=USD&to=EUR
```

---

# 🐳 Docker Services

| Container | Image | Port |
|-----------|-------|------|
| backend-api | currencyconverter | 8083:8083 |
| frontend-client | nginx:alpine | 80:80 |
| mongodb | mongo:latest | 27017:27017 |

---

# 🔮 Future Improvements

- User authentication
- Favorite currencies
- Exchange rate charts
- Dark mode
- Export conversion history
- Multi-language support

---

# 🤝 Contributing

Contributions are welcome.

1. Fork the repository

2. Create a new branch

```bash
git checkout -b feature/new-feature
```

3. Commit your changes

```bash
git commit -m "Add new feature"
```

4. Push the branch

```bash
git push origin feature/new-feature
```

5. Create a Pull Request

---

# 👨‍💻 Author

**Imashi Dilshani**

IT Undergraduate  
Horizon Campus

GitHub:
```
https://github.com/imashidilshani
```

---

# 📦 Git Commands

```bash
git add .
git commit -m "Update project documentation"
git push origin main
```
