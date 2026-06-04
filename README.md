# Basic Auth Demo — МКР2 Білет 1

## Запуск
```
mvn spring-boot:run
```
або Run → BasicAuthApplication у IntelliJ.

## Користувачі
| Login | Password | Role  |
|-------|----------|-------|
| user  | password | USER  |
| admin | admin123 | ADMIN |

## Тестування (curl)

### Публічний endpoint (без автентифікації)
```
curl http://localhost:8080/api/public/info
```

### USER — автентифікований запит
```
curl -u user:password http://localhost:8080/api/data
```

### ADMIN — захищений endpoint
```
curl -u admin:admin123 http://localhost:8080/api/admin/users
```

### Невірний пароль → 401
```
curl -u user:wrongpass http://localhost:8080/api/data
```

### USER намагається зайти в /admin → 403
```
curl -u user:password http://localhost:8080/api/admin/users
```
