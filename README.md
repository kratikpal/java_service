# Java Service

This service provides an online Java code compilation and execution API. It is part of a multi-language online compiler
system, designed to be used as a microservice within a larger architecture (see sibling services: cpp, python,
ApiGateway, eurekaServer).

## Features

- Accepts Java code via REST API
- Compiles and executes code securely in a sandboxed environment
- Returns compilation output, execution output, and error messages
- Health check endpoint

## Project Structure

```
java/
├── src/
│   └── main/
│       ├── java/com/compiler/java/
│       │   ├── JavaApplication.java           # Spring Boot main class
│       │   ├── controller/
│       │   │   ├── JavaCompilerController.java # REST endpoints
│       │   │   └── HealthCheck.java           # Health check endpoint
│       │   ├── dto/
│       │   │   ├── CodeRequest.java           # Request DTO
│       │   │   └── CodeResponse.java          # Response DTO
│       │   └── service/
│       │       └── JavaCompilerService.java   # Compilation logic
│       └── resources/
│           └── application.yml                # Spring config
├── build.gradle                               # Gradle build file
└── ...
```

## API Endpoints

### 1. Compile and Run Java Code

- **POST** `/java/compile`
- **Request Body:**
  ```json
  {
    "code": "public class Main { public static void main(String[] args) { System.out.println(\"Hello, World!\"); } }"
  }
  ```
- **Response:**
  ```json
  {
    "output": "Hello, World!\n",
    "errors": "",
    "success": true
  }
  ```

### 2. Health Check

- **GET** `/java/health`
- **Response:**
  ```json
  { "status": "UP" }
  ```

## How It Works

- Receives Java code as a string
- Writes code to a temporary file (e.g., Main.java)
- Invokes `javac` to compile the code
- Runs the compiled class in a restricted environment
- Captures stdout, stderr, and exit status
- Returns results in a JSON response

## Prerequisites

- Java 17+
- Gradle

## Build & Run

### Build

```
./gradlew build
```

### Run (Standalone)

```
./gradlew bootRun
```

### Run (JAR)

```
java -jar build/libs/java-0.0.1-SNAPSHOT.jar
```

## Configuration

Edit `src/main/resources/application.yml` for port and other Spring Boot settings.

## Security Notes

- Code execution is sandboxed, but always review and harden security for production use.
- Consider using containers or VMs for additional isolation.

## Example Usage (cURL)

```
curl -X POST http://localhost:8080/java/compile \
  -H "Content-Type: application/json" \
  -d '{"code": "public class Main { public static void main(String[] args) { System.out.println(\\\"Hello!\\\"); } }"}'
```
