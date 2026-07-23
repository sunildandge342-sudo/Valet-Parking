#ValetGo
# 🚗 Valet Parking Management System

A full-stack Valet Parking Management System built using **Spring Boot**, **Flutter**, and **PostgreSQL (Neon)**. The system helps valet staff manage vehicle parking, retrieval, parking slots, and customer notifications efficiently.

---

## ✨ Features

- Vehicle Registration
- Park Vehicle
- Request Vehicle Retrieval
- Mark Vehicle Ready
- Deliver Vehicle
- Dashboard Analytics
- Parking Slot Management
- Delivered Vehicle History
- Search by Ticket ID & Vehicle Number
- WhatsApp Customer Notifications
- RESTful APIs with Swagger Documentation

---

## 🛠 Tech Stack

### Backend
- Java 17
- Spring Boot 3
- Spring Data JPA
- Spring Web
- PostgreSQL
- Maven
- Swagger / OpenAPI

### Frontend
- Flutter
- Dart

### Database
- Neon PostgreSQL

### Deployment
- Render (Backend)
- Neon (Database)

---

## 📁 Project Structure

```
Valet_Parking_Backend
│
├── src
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   ├── dto
│   ├── config
│   └── resources
│
├── pom.xml
└── Dockerfile
```

---

## 🚘 Vehicle Workflow

```
Register Vehicle
        ↓
PARKING
        ↓
PARKED
        ↓
REQUESTED
        ↓
READY
        ↓
DELIVERED
```

---

## 📊 Dashboard

Displays:

- Total Vehicles
- Parking Vehicles
- Parked Vehicles
- Requested Vehicles
- Ready Vehicles
- Delivered Vehicles
- Total Parking Slots
- Occupied Slots
- Available Slots

---

## 🔗 API Documentation

After running the backend:

```
http://localhost:8080/swagger-ui/index.html
```

Production:

```
https://your-render-url/swagger-ui/index.html
```

---

## ⚙️ Backend Setup

Clone the repository

```bash
git clone https://github.com/your-username/Valet-Parking.git
```

Go inside the project

```bash
cd Valet-Parking
```

Run

```bash
./mvnw spring-boot:run
```

---

## 📱 Flutter Setup

```bash
flutter pub get
```

Run

```bash
flutter run
```

Build Release APK

```bash
flutter build apk --release
```

---

## 🌐 Environment Variables

```
SPRING_DATASOURCE_URL=
SPRING_DATASOURCE_USERNAME=
SPRING_DATASOURCE_PASSWORD=
PORT
```

---

## 📸 Screens

- Dashboard
- Register Vehicle
- Parking Vehicles
- Parked Vehicles
- Requested Vehicles
- Ready Vehicles
- Delivered Vehicles

---

## 👨‍💻 Author

**Sunil Dandge**

Java Backend Developer

GitHub:
https://github.com/sunildandge342-sudo

LinkedIn:
https://www.linkedin.com/in/sunildandge

---

## 📄 License

This project is created for learning and demonstration purposes.
