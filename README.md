# Smart Campus API

A RESTful API developed using JAX-RS (Jersey) for managing campus rooms, sensors, and sensor readings as part of the 5COSC022W Client-Server Architectures coursework.

---

## 📌 Project Overview

This API simulates a real-world **Smart Campus system** where facilities managers can:

* Manage rooms across campus buildings
* Register and monitor sensors (CO2, Occupancy, Lighting)
* Store and retrieve historical sensor readings

The system is designed following RESTful principles with proper resource hierarchy, HTTP status codes, and error handling.

---

## 🛠️ Technology Stack

| Technology    | Version | Purpose               |
| ------------- | ------- | --------------------- |
| Java          | 11 / 17 | Core programming      |
| JAX-RS        | 2.1     | REST API framework    |
| Jersey        | 2.34    | JAX-RS implementation |
| Apache Tomcat | 9.0     | Web server            |
| Maven         | 3.9+    | Build tool            |
| XAMPP         | Latest  | Local server          |

---

## ⚙️ Prerequisites

Make sure you have installed:

* JDK 11 or 17
* Apache Maven 3.9+
* XAMPP (with Tomcat)
* Git (optional)

---

## 🚀 How to Build and Run

### 1. Build the project

```bash
mvn clean package
```

### 2. Deploy WAR file

```bash
copy target\SmartCampusAPI.war C:\xampp\tomcat\webapps\
```

### 3. Start Tomcat

Open XAMPP Control Panel → Start **Tomcat**

### 4. Access API

```
http://localhost:8080/SmartCampusAPI/api/v1/
```

---

## 🔗 API Endpoints

### Discovery Endpoint

| Method | Endpoint   | Description  |
| ------ | ---------- | ------------ |
| GET    | `/api/v1/` | API metadata |

---

### Room Endpoints

| Method | Endpoint      | Description   | Status    |
| ------ | ------------- | ------------- | --------- |
| GET    | `/rooms`      | Get all rooms | 200       |
| POST   | `/rooms`      | Create room   | 201       |
| GET    | `/rooms/{id}` | Get room      | 200 / 404 |
| DELETE | `/rooms/{id}` | Delete room   | 204 / 409 |

---

### Sensor Endpoints

| Method | Endpoint            | Description     | Status    |
| ------ | ------------------- | --------------- | --------- |
| GET    | `/sensors`          | Get all sensors | 200       |
| GET    | `/sensors?type=CO2` | Filter by type  | 200       |
| POST   | `/sensors`          | Create sensor   | 201 / 422 |
| GET    | `/sensors/{id}`     | Get sensor      | 200 / 404 |

---

### Sensor Reading Endpoints

| Method | Endpoint                 | Description  | Status    |
| ------ | ------------------------ | ------------ | --------- |
| GET    | `/sensors/{id}/readings` | Get readings | 200       |
| POST   | `/sensors/{id}/readings` | Add reading  | 201 / 403 |

---

## 🧪 Sample cURL Commands

### Get API Info

```bash
curl -X GET http://localhost:8080/SmartCampusAPI/api/v1/
```

### Get Rooms

```bash
curl -X GET http://localhost:8080/SmartCampusAPI/api/v1/rooms
```

### Create Room

```bash
curl -X POST http://localhost:8080/SmartCampusAPI/api/v1/rooms \
-H "Content-Type: application/json" \
-d '{"name":"Lab 301","building":"Engineering","floor":3}'
```

### Create Sensor

```bash
curl -X POST http://localhost:8080/SmartCampusAPI/api/v1/sensors \
-H "Content-Type: application/json" \
-d '{"type":"CO2","roomId":"R001"}'
```

### Add Reading

```bash
curl -X POST http://localhost:8080/SmartCampusAPI/api/v1/sensors/S001/readings \
-H "Content-Type: application/json" \
-d '{"value":"480 ppm"}'
```

---

## ⚠️ Error Handling

| Error                           | Status | Description           |
| ------------------------------- | ------ | --------------------- |
| RoomNotEmptyException           | 409    | Room has sensors      |
| LinkedResourceNotFoundException | 422    | Invalid roomId        |
| SensorUnavailableException      | 403    | Sensor in maintenance |
| Exception                       | 500    | Server error          |

---

## 📊 Sample Data

### Rooms

| ID   | Name           | Building      | Floor |
| ---- | -------------- | ------------- | ----- |
| R001 | Lecture Hall A | Main Building | 2     |
| R002 | Computer Lab   | Science Block | 1     |

### Sensors

| ID   | Type      | Room | Status |
| ---- | --------- | ---- | ------ |
| S001 | CO2       | R001 | ACTIVE |
| S002 | OCCUPANCY | R001 | ACTIVE |

---

## 🧠 Report Answers

### Q: JAX-RS Lifecycle?

Each request creates a new instance (**per-request lifecycle**).
Shared data must be stored in a singleton (DataStore) using thread-safe structures.

---

### Q: Why HATEOAS?

* No hardcoded URLs
* API evolves without breaking clients
* Self-discoverable

---

### Q: DELETE idempotent?

Yes. First delete removes resource, next calls return 404 but state unchanged.

---

### Q: Why QueryParam?

* Optional
* Supports multiple filters
* REST standard

---

### Q: Why 422 instead of 404?

* Endpoint exists
* Payload is valid
* Only reference inside is wrong

---

### Q: Stack trace risk?

Leaks:

* File paths
* Code structure
* Vulnerabilities

---

### Q: Why Filters?

* No duplication
* Automatic logging
* Clean code

---

## 📁 Project Structure

```
SmartCampusAPI/
├── config/
├── models/
├── resources/
├── exceptions/
├── filters/
├── service/
└── pom.xml
```

---

## 🛠️ Troubleshooting

| Problem             | Solution             |
| ------------------- | -------------------- |
| Tomcat not starting | Set JAVA_HOME        |
| 404 error           | Check WAR deployment |
| JSON error          | Set Content-Type     |
| Port busy           | Change port          |

---

## 👤 Author

| Detail     | Info             |
| ---------- | ---------------- |
| Name       | RANSINI        |
| Student ID | w2052289 | 20221014         |
| Module     | 5COSC022W        |
| Coursework | Smart Campus API |

---

## 📄 License

This project is developed for academic purposes (University coursework).

---
