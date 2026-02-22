
# 🏨 Spring Boot Hotel Booking System

Backend-приложение для бронирования отелей с поддержкой REST API, безопасности, фильтрации, пагинации и статистики.

---

## 🚀 Стек технологий

- Java 21
- Spring Boot 3.5
- Spring Web
- Spring Security (Basic Auth)
- Spring Data JPA (PostgreSQL)
- Spring Data MongoDB
- Spring Kafka
- Hibernate
- PostgreSQL
- MongoDB
- Apache Kafka + ZooKeeper
- Docker / Docker Compose
- Postman

---

## 📚 API Reference

## 📑 Содержание
1. [Авторизация](#-авторизация)
2. [Users API](#-users-api)
3. [Hotels API](#-hotels-api)
4. [Rooms API](#-rooms-api)
5. [Bookings API](#-bookings-api)
6. [Stats API](#-stats-api)
7. [Формат ошибок](#-формат-ошибок)

---

## 🔐 Авторизация

Все эндпоинты (кроме регистрации пользователя) защищены **Basic Auth**.

Роли:
- **USER** — просмотр, поиск, бронирование, изменение рейтинга.
- **ADMIN** — полный доступ + управление сущностями и статистика.

---

## 👤 Users API

### Регистрация пользователя (без авторизации)
`POST /api/users/register?role=USER|ADMIN`

**Body**
```json
{
  "username": "user1",
  "password": "pass123",
  "email": "user1@mail.com"
}
```

**Response 201**

### Получить пользователя по id
`GET /api/users/{id}` *(USER, ADMIN)*


**Response 200**

### Получить пользователя по username
`GET /api/users/by-username/{username}` *(USER, ADMIN)*

**Response 200**


### Обновить пользователя
`PUT /api/users/{id}` *(USER, ADMIN)*


**Body**
```json
{
  "username": "user1",
  "password": "pass123",
  "email": "user1@mail.com"
}
```

**Response 200**

### Удалить пользователя
`DELETE /api/users/{id}` *(USER, ADMIN)*

**Response 204 No Content**


---

## 🏨 Hotels API

### Получить отель по id
`GET /api/hotels/{id}` *(USER, ADMIN)*

**Response 200**

---

### Создать отель
`POST /api/hotels` *(ADMIN)*

```json
{
  "name": "Hilton Garden Inn",
  "adTitle": "Комфортный отель в центре",
  "city": "Moscow",
  "address": "Tverskaya 1",
  "distanceFromCenterKm": 0.8
}
```

**Response 201**

---

### Обновить отель
`PUT /api/hotels/{id}` *(ADMIN)*

**Response 200**

---

### Удалить отель
`DELETE /api/hotels/{id}` *(ADMIN)*

**Response 204 No Content**

---

### Поиск отелей (фильтрация + пагинация)
`GET /api/hotels/search`

Параметры:
- id
- name
- adTitle
- city
- address
- distanceFromCenterKm
- rating
- ratingsCount
- page, size

**Response 200**

---

### Изменение рейтинга отеля
`PATCH /api/hotels/{id}/rating?mark=1..5` *(USER, ADMIN)*

**Response 200**

---

## 🛏 Rooms API

### Создать комнату
`POST /api/rooms` *(ADMIN)*

```json
{
  "hotelId": 2,
  "name": "Стандарт",
  "description": "Уютный номер",
  "roomNumber": "101",
  "price": 4500.00,
  "maxOccupancy": 2,
  "unavailableDates": ["2026-03-01", "2026-03-02"]
}
```

**Response 201**

---

### Получить комнату по id
`DELETE /api/rooms/{id}` *(USER, ADMIN)*

**Response 200**

---

### Обновить комнату
`PUT /api/rooms/{id}` *(ADMIN)*

```json
{
  "hotelId": 2,
  "name": "Стандарт",
  "description": "Уютный номер",
  "roomNumber": "101",
  "price": 4500.00,
  "maxOccupancy": 2,
  "unavailableDates": ["2026-03-01", "2026-03-02"]
}
```

**Response 200**

---

### Удалить комнату
`DELETE /api/rooms/{id}` *(ADMIN)*

**Response 204 No Content**

---

### Поиск комнат (с датами)
`GET /api/rooms/search` *(USER, ADMIN)*

Фильтры:
- id
- name
- minPrice / maxPrice
- guests
- hotelId
- checkIn + checkOut
- page, size

**Response 200**

---

## 📅 Bookings API

### Создание бронирования
`POST /api/bookings` *(USER, ADMIN)*

```json
{
  "roomId": 10,
  "userId": 1,
  "checkIn": "2026-03-01",
  "checkOut": "2026-03-05"
}
```

**Response 201**

---

### Список бронирований
`GET /api/bookings?page=0&size=10` *(ADMIN)*

**Response 200**

---

## 📊 Stats API

### Экспорт статистики в CSV
`GET /api/stats/export` *(ADMIN)*

Возвращает файл CSV со статистикой:
- USER_REGISTERED
- ROOM_BOOKED

---

## ❗ Формат ошибок

```json
{
  "status": 400,
  "message": "Validation error",
  "timestamp": "2026-02-22T10:59:28.243Z"
}
```

## 🐳 Запуск проекта

```bash
cd docker
docker compose up --build
```

---