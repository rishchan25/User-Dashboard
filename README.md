# User Dashboard - Spring Boot REST API

A Spring Boot application with MySQL database that exposes a REST API and a React UI for a user dashboard with pagination support (limit and skip).

## Prerequisites

- Java 17+
- Maven 3.6+
- MySQL 8+ (running on localhost:3306)
- Node.js 18+ (for building the React UI; Maven can install it automatically)

## Database Setup

1. Ensure MySQL is running
2. Update `src/main/resources/application.properties` if your MySQL credentials differ:
   - `spring.datasource.username` (default: root)
   - `spring.datasource.password` (default: root)

The database `user_dashboard` will be created automatically if it doesn't exist.

## Troubleshooting

- **Restart/startup errors:** Ensure MySQL is running and credentials in `application.properties` are correct. If port 8081 is in use, stop the other process or set `server.port` to a different value.
- **Frontend API calls failing:** The app runs on port 8081. The Vite dev proxy and all curl examples use 8081. If you change the port, update `frontend/vite.config.js` proxy target as well.

## Running the Application

**Option 1: Build and run (UI included)**

```bash
mvn clean package -Pfrontend
mvn spring-boot:run
```

The `-Pfrontend` profile builds the React UI into `src/main/resources/static` and serves it from the root URL.

**Option 2: Run without rebuilding UI**

```bash
mvn spring-boot:run
```

> The UI must be built at least once (`mvn package -Pfrontend` or `cd frontend && npm run build`).

**Option 3: Frontend development (hot reload)**

Run the backend and frontend separately:

```bash
# Terminal 1 - Backend
mvn spring-boot:run

# Terminal 2 - Frontend (proxies /api to backend)
cd frontend && npm install && npm run dev
```

Open http://localhost:5173 for the React dev server (proxies API to port 8081).

## React UI

The user dashboard UI (`frontend/`) is a React app (Vite + React 18) that provides:

| Feature | Description |
|---------|-------------|
| List users | Paginated table with limit/skip controls |
| Create user | Modal form to add new users |
| Update user | Edit existing users |
| Delete user | Confirmation dialog before delete |

Build output goes to `src/main/resources/static` and is served at `http://localhost:8081/` when the Spring Boot app runs. The UI uses Redux and Redux Saga for state management and API side effects.

## Spring Boot Actuator

The application includes Spring Boot Actuator for monitoring and health checks. Exposed endpoints:

| Endpoint | URL | Description |
|----------|-----|-------------|
| Health | `GET /actuator/health` | Application and database health status |
| Info | `GET /actuator/info` | Application info |
| Metrics | `GET /actuator/metrics` | Available metrics |
| Specific metric | `GET /actuator/metrics/{name}` | A specific metric (e.g. `jvm.memory.used`) |

**Examples:**
```bash
curl http://localhost:8081/actuator/health
curl http://localhost:8081/actuator/info
curl http://localhost:8081/actuator/metrics
```

## Running Tests

```bash
mvn test
```

## Unit Tests

The project includes unit tests for all layers. Tests use JUnit 5, Mockito, MockMvc, and H2 (for repository tests).

### UserDashboardControllerTest (`controller/UserDashboardControllerTest.java`)

| Test | Description |
|------|-------------|
| `getUsers_shouldReturnUsersWithPagination` | GET returns users with pagination metadata |
| `getUsers_withLimitAndSkip_shouldPassParamsToService` | limit and skip params passed to service |
| `getUsers_withInvalidLimit_shouldClampToValidRange` | limit clamped to max 100 |
| `getUsers_withNegativeSkip_shouldClampToZero` | negative skip clamped to 0 |
| `createUser_shouldReturn201WithCreatedUser` | POST returns 201 with created user |
| `updateUser_whenUserExists_shouldReturn200WithUpdatedUser` | PUT returns 200 with updated user |
| `updateUser_whenUserNotFound_shouldReturn404` | PUT returns 404 when user not found |
| `deleteUser_whenUserExists_shouldReturn204` | DELETE returns 204 on success |
| `deleteUser_whenUserNotFound_shouldReturn404` | DELETE returns 404 when user not found |

### UserServiceTest (`service/UserServiceTest.java`)

| Test | Description |
|------|-------------|
| `getUsers_shouldReturnPaginatedUsers` | Returns paginated users from repository |
| `getUsers_withSkip_shouldCalculateCorrectPage` | Calculates correct page from skip/limit |
| `getTotalCount_shouldReturnRepositoryCount` | Returns total count |
| `findById_whenUserExists_shouldReturnUser` | Returns user when found |
| `findById_whenUserNotExists_shouldReturnEmpty` | Returns empty when not found |
| `createUser_shouldSaveAndReturnUser` | Saves and returns created user |
| `updateUser_whenUserExists_shouldUpdateAndReturnUser` | Updates and returns user |
| `updateUser_whenUserNotExists_shouldReturnEmpty` | Returns empty when not found |
| `deleteUser_whenUserExists_shouldReturnTrueAndDelete` | Deletes and returns true |
| `deleteUser_whenUserNotExists_shouldReturnFalse` | Returns false when not found |

### UserTest (`entity/UserTest.java`)

| Test | Description |
|------|-------------|
| `defaultConstructor_shouldCreateEmptyUser` | Default constructor creates empty user |
| `constructor_withAllFields_shouldSetValues` | All-args constructor sets values |
| `setters_shouldUpdateValues` | Setters update fields correctly |
| `getters_shouldReturnSetValues` | Getters return set values |

### DataLoaderTest (`config/DataLoaderTest.java`)

| Test | Description |
|------|-------------|
| `initDatabase_whenDatabaseEmpty_shouldLoadDummyUsers` | Loads 12 dummy users when DB is empty |
| `initDatabase_whenDatabaseNotEmpty_shouldNotLoadUsers` | Skips loading when DB already has data |

### UserRepositoryTest (`repository/UserRepositoryTest.java`)

| Test | Description |
|------|-------------|
| `save_shouldPersistUser` | Persists user to database |
| `findAllByOrderByCreatedAtDesc_shouldReturnUsersSortedByCreatedAt` | Returns users sorted by createdAt desc |
| `findById_whenUserExists_shouldReturnUser` | Finds user by id |
| `findById_whenUserNotExists_shouldReturnEmpty` | Returns empty when not found |
| `deleteById_shouldRemoveUser` | Removes user from database |
| `count_shouldReturnTotalUsers` | Returns total user count |

> **Note:** Repository tests use `@DataJpaTest` with an embedded H2 database, so they run without MySQL.

## REST API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users` | List users (supports `limit` and `skip` query params) |
| POST | `/api/users` | Create user |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |

### GET Users (with limit and skip)

**Endpoint:** `GET /api/users`

**Query Parameters:**
| Parameter | Default | Description |
|-----------|---------|-------------|
| limit | 10 | Number of users to return (max 100) |
| skip | 0 | Number of users to skip (for pagination) |

**Examples:**
```bash
# Get first 10 users
curl "http://localhost:8081/api/users"

# Get 5 users, skip first 5
curl "http://localhost:8081/api/users?limit=5&skip=5"

# Get 20 users, skip first 20 (page 2)
curl "http://localhost:8081/api/users?limit=20&skip=20"
```

**Response:**
```json
{
  "users": [
    {
      "id": 1,
      "name": "Alice Johnson",
      "email": "alice.johnson@example.com",
      "role": "Admin",
      "status": "Active",
      "createdAt": "2024-02-10T12:00:00"
    }
  ],
  "total": 12,
  "limit": 10,
  "skip": 0
}
```

### POST Create User

**Endpoint:** `POST /api/users`

**Request body:**
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "role": "User",
  "status": "Active"
}
```

**Response:** `201 Created` with the created user (including id and createdAt).

**Example:**
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","role":"User","status":"Active"}'
```

### PUT Update User

**Endpoint:** `PUT /api/users/{id}`

**Request body:**
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "role": "Moderator",
  "status": "Inactive"
}
```

**Response:** `200 OK` with updated user, or `404 Not Found` if user does not exist.

**Example:**
```bash
curl -X PUT http://localhost:8081/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice Updated","email":"alice@example.com","role":"Admin","status":"Inactive"}'
```

### DELETE User

**Endpoint:** `DELETE /api/users/{id}`

**Response:** `204 No Content` on success, or `404 Not Found` if user does not exist.

**Example:**
```bash
curl -X DELETE http://localhost:8081/api/users/1
```

## Dummy Data

On first startup, 12 dummy users are automatically inserted into the database (Admin, User, Moderator roles with Active/Inactive status).


