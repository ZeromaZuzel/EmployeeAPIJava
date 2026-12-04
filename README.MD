# Employee API

REST API for managing employees, built with Spring Boot and MySQL.

## Tech stack

- Java 17
- Spring Boot 2.7.18
- Gradle 8.14.8 (wrapper)
- MySQL 8.4.13 (Docker)
- H2 2.1.214 (tests only)
- springdoc-openapi 1.8.0
- JUnit 5.8.2 and Mockito 4.5.1
- Lombok 1.18.30

## Requirements

Install these with your system's usual method. Any operating system works.

### JDK 17

- Required version: Java 17.
- The build compiles with Java 17 and does not download it, JDK 17 must be installed.
- Gradle 8.14.8 with `JAVA_HOME` must point to a JDK between 17 and 24, because that
  Gradle version does not run on Java 25 or later.

### Docker

- A running Docker engine, (Docker Desktop, Colima, Rancher Desktop or Docker
  Engine on Linux)
- Docker Compose 2.1.1 or later, used as `docker compose` witn the `--wait` parameter.
- The engine must be started before running any `docker compose` command.

### Gradle

- No installation needed. The project includes the Gradle wrapper, which downloads
  Gradle 8.14.8 the first time it runs.
- Use `./gradlew` on macOS and Linux, and `.\gradlew.bat` on Windows.

### Free ports

- `3306` for MySQL.
- `8080` for the app.

## Configuration

### Environment variables

Database credentials are kept in a `.env` file in the project root. It is listed in
`.gitignore` and must never be committed. Create it from the example:

```bash
cp .env.example .env
```

- `DB_USER`: application database user. Used by MySQL and the app.
- `DB_PASSWORD`: password for `DB_USER`. Used by MySQL and the app.
- `DB_ROOT_PASSWORD`: MySQL root password. Used by MySQL only.
- `API_USER`: user name for calling the API with HTTP Basic. Used by the app.
- `API_PASSWORD`: password for `API_USER`. Used by the app.
- `DB_HOST`: database host, optional. Defaults to `localhost`. 

Docker Compose reads `.env` from `application.yml`

**The app is started from the project root:**


```yaml
spring:
  config:
    import: optional:file:.env[.properties]
```

## Docker

`compose.yml` runs one service, `mysql`:

- Image: `mysql:8.4.13`
- Database: `employees_db`
- Port: `127.0.0.1:3306`, only reachable from this machine
- Data volume: `mysql_data`, keeps the data between restarts
- Init script: `docker/init.sql`, mounted into `/docker-entrypoint-initdb.d/`
- Health check: `mysqladmin ping` over TCP every 5 seconds, up to 20 retries

### Init script

`docker/init.sql` creates the `employees` table and inserts sample employees.

MySQL runs it **only when the data volume is empty**, that is, on the very first start.
After editing it, delete the volume so it runs again. This **deletes all data** in the
database:

```bash
docker compose down -v
docker compose up -d --wait
```
### Database

- Start MySQL and wait until it is ready: `docker compose up -d --wait`
- Check the container status: `docker compose ps`
- Show MySQL logs: `docker compose logs mysql`
- Stop MySQL, keep the data: `docker compose stop`
- Remove the container, keep the data: `docker compose down`
- Remove the container and **delete the data**: `docker compose down -v`
- Open a MySQL shell:

  ```bash
  docker compose exec mysql sh -c 'mysql -u"$MYSQL_USER" -p"$MYSQL_PASSWORD" employees_db'
  ```

### Application

- Run the tests: `./gradlew test`
- Build the jar (also runs the tests): `./gradlew build`
- Run the app: `./gradlew bootRun`
- Run the built jar: `java -jar build/libs/employee-api-0.0.1-SNAPSHOT.jar`

## API documentation

With the app running:

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI (JSON): http://localhost:8080/v3/api-docs
- OpenAPI (YAML): http://localhost:8080/v3/api-docs.yaml

