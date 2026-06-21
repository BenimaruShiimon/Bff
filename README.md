# 🚀 User & Order Microservices with BFF Pattern

## 📋 О проекте

Проект демонстрирует реализацию **микросервисной архитектуры** с использованием паттерна **BFF (Backend for Frontend)**. Состоит из трёх независимых сервисов:

- **User Service** — управление пользователями
- **Order Service** — управление заказами
- **BFF Service** — агрегация данных для фронтенда

---

## 🛠️ Технологии

| Технология | Версия | Назначение |
|------------|--------|------------|
| **Java** | 21+    | Язык программирования |
| **Spring Boot** | 4.0.0x | Фреймворк для микросервисов |
| **Spring Web** | -      | REST API |
| **Lombok** | -      | Сокращение кода (геттеры/сеттеры) |
| **RestClient** | -      | HTTP-клиент для взаимодействия сервисов |
| **Maven** | -      | Сборка проекта |

---


---

## 🚀 Запуск

### 1. Запуск User Service
```bash
cd user-service
./mvnw spring-boot:run

2. Запуск Order Service

bash
cd order-service
./mvnw spring-boot:run
3. Запуск BFF Service

bash
cd bff-service
./mvnw spring-boot:run
Или запуск всех сервисов одной командой (Linux/Mac):

bash
cd user-service && ./mvnw spring-boot:run &
cd order-service && ./mvnw spring-boot:run &
cd bff-service && ./mvnw spring-boot:run &
Или через Maven (из корня проекта):

bash
mvn spring-boot:run -pl user-service &
mvn spring-boot:run -pl order-service &
mvn spring-boot:run -pl bff-service &

📡 API Документация

1️⃣ User Service (Порт: 8081)

GET /api/users/{userId}

Получение информации о пользователе

Пример запроса:

bash
GET http://localhost:8081/api/users/1
Пример ответа:

json
{
  "id": 1,
  "fullName": "Афанасьев Карл Вилордович",
  "address": "город Санкт-Питербург, ул.Красного Октября, д.123, кв.45",
  "phoneNumber": "8-988-888-12-34",
  "email": "LeninIsAlive@yandex.ru"
}
Коды ответа:

200 OK — пользователь найден
404 Not Found — пользователь не найден


2️⃣ Order Service (Порт: 8082)

GET /api/orders/by-user/{user}

Получение всех заказов пользователя

Пример запроса:

bash
GET http://localhost:8082/api/orders/by-user/1
Пример ответа:

json
[
  {
    "id": 1,
    "userId": 1,
    "amount": 20000.0,
    "currency": "RUB",
    "orderLines": [
      {
        "id": 1,
        "productName": "Виски 'Забористый Ежик'",
        "productCount": 2,
        "price": 3500.0
      },
      {
        "id": 2,
        "productName": "Сырок 'Янтарь'",
        "productCount": 1,
        "price": 70.0
      }
    ]
  }
]
3️⃣ BFF Service (Порт: 8083)

GET /api/site-bff/user/{userId}

Получение профиля пользователя и его заказов (агрегированные данные)

Пример запроса:

bash
GET http://localhost:8083/api/site-bff/user/1
Пример ответа:

json
{
  "users": {
    "id": 1,
    "fullName": "Афанасьев Карл Вилордович",
    "address": "город Санкт-Питербург, ул.Красного Октября, д.123, кв.45",
    "phoneNumber": "8-988-888-12-34",
    "email": "LeninIsAlive@yandex.ru"
  },
  "orders": [
    {
      "id": 1,
      "userId": 1,
      "amount": 20000.0,
      "currency": "RUB",
      "orderLines": [
        {
          "id": 1,
          "productName": "Виски 'Забористый Ежик'",
          "productCount": 2,
          "price": 3500.0
        },
        {
          "id": 2,
          "productName": "Сырок 'Янтарь'",
          "productCount": 1,
          "price": 70.0
        },
        {
          "id": 3,
          "productName": "Сигареты 'Святой Петр'",
          "productCount": 1,
          "price": 270.0
        }
      ]
    }
  ]
}
Коды ответа:

200 OK — данные успешно получены
404 Not Found — пользователь не найден


🧪 Тестовые данные

Пользователи (User Service):

ID	ФИО	Телефон	Email
1	Афанасьев Карл Вилордович	8-988-888-12-34	LeninIsAlive@yandex.ru
2	Кривов Василий Поликарпович	8-905-882-22-00	EchPochMack@yandex.ru
3	Кривич Святослав Вернидубович	8-999-666-61-16	YkyShuS@yandex.ru
Заказы (Order Service):

ID	User ID	Сумма	Валюта	Товары
1	1	20000.0	RUB	Виски, Сырок, Сигареты
2	2	10000.0	EUR	Гитара, Набор гитариста
3	3	60000.0	RUB	Клыки, Спрей, Пластинка
🔍 Тестирование

Через curl:

bash
# Получить пользователя
curl -X GET http://localhost:8081/api/users/1

# Получить заказы
curl -X GET http://localhost:8082/api/orders/by-user/1

# Получить агрегированные данные через BFF
curl -X GET http://localhost:8083/api/site-bff/user/1
Через Postman:

Импортируйте коллекцию (если есть)
Или создайте запросы вручную:

Method: GET
URL: http://localhost:8083/api/site-bff/user/1
Через браузер:

Просто откройте в браузере:

text
http://localhost:8083/api/site-bff/user/1

🎯 Особенности реализации

✅ BFF Service

Не хранит данные — только агрегирует
Преобразует данные в удобный для фронтенда формат
Обрабатывает ошибки — возвращает 404 если пользователь не найден
Использует RestClient для HTTP-запросов к другим сервисам
✅ Паттерн BFF

Клиент делает один запрос вместо двух
Упрощает работу фронтенда
Снижает нагрузку на сеть


🐛 Возможные проблемы и решения

1. Сервисы не стартуют — порт занят

Измените порт в application.properties:

properties
server.port=8084  # другой свободный порт
2. Ошибка подключения между сервисами

Убедитесь, что все сервисы запущены:

properties
# bff-service/application.properties
user-service.url=http://localhost:8081
order-service.url=http://localhost:8082
3. Проблемы с кодировкой (русские символы)

В application.properties добавлено:

properties
spring.servlet.encoding.charset=UTF-8
spring.servlet.encoding.force=true
spring.jackson.encoding=UTF-8

📊 Диаграмма последовательности

Клиент → BFF → User Service → BFF → Клиент
         ↓                     ↑
         └→ Order Service ─────┘

1. Клиент → BFF: GET /api/site-bff/user/1
2. BFF → User Service: GET /api/users/1
3. User Service → BFF: User data
4. BFF → Order Service: GET /api/orders/by-user/1
5. Order Service → BFF: Orders data
6. BFF → Клиент: Aggregated response