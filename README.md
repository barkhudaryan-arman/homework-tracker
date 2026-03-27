# Homework Tracker API 📚

REST API сервис для проверки домашних заданий.
Проект разработан для демонстрации навыков работы с актуальным стеком Java-разработчика.

## 🛠 Технологии (Tech Stack)
- **Java 17** (Core, Collections, Stream API)
- **Spring Boot 3** (Web, Data JPA, Security)
- **Spring Security** (Basic Auth, BCrypt, Role-Based Access Control)
- **PostgreSQL** + **Hibernate** (ORM, Entity relationships)
- **Maven** (Сборка проекта)
- **Git** (Контроль версий)

## ⚙️ Функционал
Система поддерживает две роли пользователей: `STUDENT` и `MENTOR`.
* **Студент:** может зарегистрироваться, отправить ссылку на GitHub с домашним заданием.
* **Ментор:** может просматривать очередь непроверенных работ, оставлять комментарии и менять статус задания (IN_PROGRESS -> APPROVED/REJECTED).
* **Безопасность:** пароли хэшируются (BCrypt), эндпоинты защищены в зависимости от роли (401/403 ошибки при попытке нарушения прав).