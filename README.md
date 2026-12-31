# C-Cell Notification API

[![CI](https://github.com/icarusiftctts/ccell_notification_api/actions/workflows/ci.yml/badge.svg)](https://github.com/icarusiftctts/ccell_notification_api/actions/workflows/ci.yml)

The push notification backend for the **LNMIIT Counselling Cell (C-Cell) app**, which helps students find their way around campus life. Coordinators post an announcement once, and it reaches students on Android and the web.

Built with Java 21, Spring Boot 3.5, MySQL and Firebase Cloud Messaging. The Flutter app lives in [ccell2026/ccell](https://github.com/ccell2026/ccell).

## What it does

- Sends a notification to everyone, or only to subscribers of a topic
- Keeps a history of notifications that the app can show later
- Registers devices for signed-in users and guests, and links a guest's device to their account after login
- Sends in batches of 500, the FCM limit
- Reaches mobile clients through native FCM topics, and web clients through subscriptions stored in MySQL

```mermaid
flowchart LR
    A[Coordinator] -->|POST /api/notifications| B[Spring Boot API]
    B --> C[(MySQL)]
    B --> D[Firebase Cloud Messaging]
    D --> E[Android app]
    D --> F[Web app]
```

## API

| Method | Route | Purpose |
|---|---|---|
| `GET` | `/api/notifications` | Notification history |
| `POST` | `/api/notifications` | Save and send a notification (approved senders only) |
| `POST` | `/api/notifications/register-token` | Register a device token |
| `POST` | `/api/notifications/subscribe-topic` | Subscribe a device to a topic |
| `DELETE` | `/api/notifications/unsubscribe-topic` | Unsubscribe a device from a topic |
| `POST` | `/api/notifications/merge-user` | Link a guest's devices to an account |
| `GET` | `/health`, `/ping` | Health checks |

## Run it locally

You need Java 21, Maven, MySQL 8 and a Firebase service account.

```bash
git clone https://github.com/icarusiftctts/ccell_notification_api.git
cd ccell_notification_api

export SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/notification_db
export SPRING_DATASOURCE_USERNAME=your_user
export SPRING_DATASOURCE_PASSWORD=your_password
export FIREBASE_CONFIG_BASE64=$(base64 -w0 service-account.json)

mvn spring-boot:run
```

The app checks that all four variables are set before it starts. It does not create the database tables (`ddl-auto=none`), so create the schema first. Never commit the service account file.

### Docker

```bash
docker build -t ccell-notification-api .
docker run -p 8080:8080 --env-file .env ccell-notification-api
```

`render.yaml` describes the Render deployment.

## Project layout

```
src/main/java/com/example/
├── controller/   REST endpoints and health checks
├── service/      FCM delivery, sender approval, Firebase setup
├── repository/   Spring Data JPA repositories
├── model/        Notification, FCMToken, TopicSubscription
├── dto/          Request bodies
└── config/       CORS
```

## License

[MIT](LICENSE)

## Author

[Praneel Dev](https://github.com/icarusiftctts)
