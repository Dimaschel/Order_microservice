# Order_microservice
### Архитектура проекта
```text
 HTTP POST
    v
+-----------------+                   +------------+
|  ORDER-SERVICE  | -----------------> |  ORDER_DB  |
+-----------------+                    +------------+
 |              ^
 | order-topic  | payment-result-topic
 v              |
+-----------------+                    +------------+
| PAYMENT-SERVICE | -----------------> | PAYMENT_DB |
+-----------------+                    +------------+
 

Каждый сервис имеет собственную базу данных, обмен данными между сервисами происходит через Kafka

Java 17 
Kafka
PostgreSQL
Docker - для БД и кафки
JPA