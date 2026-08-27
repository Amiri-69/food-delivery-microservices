# Food Delivery Microservices

Микросервисное backend-приложение для управления заказами, оплатой и доставкой.

## Архитектура

Проект состоит из трёх микросервисов:

- **Order Service** — создание и управление заказами
- **Payment Service** — обработка оплаты
- **Delivery Service** — назначение курьера

Взаимодействие между сервисами реализовано через REST и Apache Kafka.

## Технологии

- Java 21
- Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- Apache Kafka
- Gradle
- Docker / Docker Compose

## Основной сценарий

```text
Создание заказа
      ↓
Оплата
      ↓
Kafka: orders.events
      ↓
Назначение курьера
      ↓
Kafka: delivery.events
      ↓
Заказ получает статус DELIVERY_ASSIGNED