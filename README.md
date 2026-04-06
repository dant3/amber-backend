# Amber Backend

REST API backend на Kotlin + Spring Boot.

## Требования

- JDK 21+ (или Docker)
- Docker & Docker Compose (для запуска через контейнеры)

## Быстрый старт

### Через Docker Compose (рекомендуется)

```bash
docker compose up --build
```

Поднимает PostgreSQL и приложение. API доступен на `http://localhost:8080`.

### Локальная разработка

1. Поднять базу:

```bash
docker compose up db
```

2. Запустить приложение:

```bash
./gradlew bootRun
```

## Сборка

```bash
./gradlew build        # сборка + тесты
./gradlew build -x test # сборка без тестов
./gradlew bootJar      # только fat JAR
```

## Конфигурация

Настройки задаются через переменные окружения (значения по умолчанию для локальной разработки уже заданы):

| Переменная | По умолчанию | Описание |
|---|---|---|
| `DB_HOST` | `localhost` | Хост PostgreSQL |
| `DB_PORT` | `5432` | Порт PostgreSQL |
| `DB_NAME` | `amber` | Имя базы данных |
| `DB_USERNAME` | `amber` | Пользователь БД |
| `DB_PASSWORD` | `amber` | Пароль БД |
| `SERVER_PORT` | `8080` | Порт приложения |

## Миграции БД

Используется [Flyway](https://flywaydb.org/). Миграции лежат в `src/main/resources/db/migration/` и применяются автоматически при старте приложения.

Формат имени файла: `V{версия}__{описание}.sql` (два подчеркивания).

Пример:
```
V1__init.sql
V2__create_users_table.sql
V3__add_email_index.sql
```

## Тесты

```bash
./gradlew test
```

## Стек

- **Kotlin** 2.3 + **Spring Boot** 3.5
- **PostgreSQL** 16
- **Flyway** — миграции БД
- **Gradle** 9.4 (Kotlin DSL)
- **JDK** 21 (Eclipse Temurin)
