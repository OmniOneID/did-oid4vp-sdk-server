# Verifier Example Server

This is an example application server that demonstrates how to integrate and use the OID4VP SDK Server for implementing a Verifiable Presentation verifier.

## Overview

The Verifier Example Server showcases a complete implementation of an OID4VP (OpenID for Verifiable Presentations) verifier using the `did-oid4vp-sdk-server` SDK. It provides practical examples for session management, authorization request handling, and VP token verification.

## Project Structure
```
verifier-example-server
├── did-oid4vp-sdk-server/          # OID4VP SDK (included as subproject)
│   └── libs/                       # Bundled SDK dependencies (includes OID4VC Formatter SDK JAR)
├── libs/                           # External SDK dependencies
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/did/oid4vc/verifier/
│       │       ├── config/         # Spring configuration classes
│       │       ├── controller/     # REST API controllers
│       │       ├── repository/     # JPA entities and repositories
│       │       └── VerifierApplication.java
│       └── resources/
│           ├── application.yml     # Main configuration
│           ├── application-jpa.yml # JPA mode configuration
│           ├── application-file.yml# File mode configuration
│           ├── db/                 # Liquibase changelog files
│           ├── oid4vp/             # OID4VP configuration files
│           └── templates/          # Thymeleaf templates
├── build.gradle
└── settings.gradle
```

## Build

### Build the project
```bash
./gradlew clean build
```

### Run the application
```bash
./gradlew bootRun
```

The server will start on `http://localhost:8088` by default.

## Configuration

The application supports two repository modes:

| Mode | Description | Configuration |
|------|-------------|---------------|
| **JPA** (default) | Database-backed storage | `spring.profiles.active=jpa` |
| **File** | File-based configuration | `spring.profiles.active=file` |

### JPA Mode (Default)

Requires a PostgreSQL database. Configure the connection in `application-jpa.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5430/verifier
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
```

### File Mode

Uses JSON configuration files without a database. Enable by setting the active profile to `file`.

## API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/oid4vp/initiate` | POST | Initiate a verification session |
| `/oid4vp/request/{request_id}` | GET | Get Authorization Request (JAR) |
| `/oid4vp/response` | POST/GET | Receive and verify VP Token |
| `/wallet/public-keys.json` | GET | Retrieve preregistered client_id public keys (EUDI Wallet interop, temporary) |

## Testing & Configuration

After running the server, the following endpoints are available for development and testing:

| Endpoint | Description |
|----------|-------------|
| `http://localhost:8088/oid4vp/test` | Interactive test page for verifying OID4VP protocol flows |
| `http://localhost:8088/oid4vp/config` | Runtime configuration page (changes take effect immediately) |

## Related Documents

- [OID4VP SDK Integration Guide](../../docs/api/OID4VP_SDK-INTEGRATION_GUIDE.md)
- [OID4VP SDK API Reference](../../docs/api/OID4VP_SDK-SERVER_API.md)
- [OID4VP SDK Error Codes](../../docs/api/OID4VPSDKError.md)
- [Formatter SDK Error Codes](../../docs/api/FormatterSDKError.md)

## License

[Apache 2.0](../../LICENSE)
