OID4VP SDK Server
==

Welcome to the OID4VP SDK Server Repository. <br>
This repository contains the source code, documentation, and related resources for the OID4VP (OpenID for Verifiable Presentations) SDK Server.

## Project Structure

This repository consists of two main components:

| Component | Item | Description |
|-----------|------|-------------|
| **OID4VP SDK Server** | [did-oid4vp-sdk-server](source/verifier-example-server/did-oid4vp-sdk-server) | Core SDK library implementing the OID4VP protocol |
| **OID4VC Formatter SDK** | did-oid4vc-formatter-sdk-server | Format-specific VP verifier and VC generator SDK (JAR) |
| **Verifier Example Server** | [verifier-example-server](source/verifier-example-server) | Example application server built using the SDK |

> **Note**: `did-oid4vp-sdk-server` is the actual SDK, and `verifier-example-server` is an example application that integrates this SDK. For SDK integration methods, please refer to the example server implementation or the [OID4VP SDK Integration Guide](docs/api/OID4VP_SDK-INTEGRATION_GUIDE.md).

## Software Specifications
| Category | Details |
|----------|---------|
| OS | macOS / Linux / Windows 10 or later |
| Language | Java 21 or later |
| Framework | Spring Boot 3.2.4 |
| IDE | IntelliJ IDEA |
| Build System | Gradle 8.0 or later |
| Compatibility | JDK 21 or later |
| Docker | Docker and Docker Compose installation required |
| Other Requirements | Minimum 2GB RAM, 10GB disk space |

## Folder Structure
Overview of the main folders and documents in the project directory:

```
did-oid4vp-sdk-server
├── CHANGELOG.md
├── CLA.md
├── CODE_OF_CONDUCT.md
├── CONTRIBUTING.md
├── LICENSE
├── dependencies-license.md
├── MAINTAINERS.md
├── README.md
├── README_ko.md
├── RELEASE-PROCESS.md
├── SECURITY.md
├── docs
│   └── api
│       ├── OID4VP_SDK-SERVER_API.md
│       ├── OID4VP_SDK-SERVER_API_ko.md
│       ├── OID4VP_SDK-INTEGRATION_GUIDE.md
│       ├── OID4VP_SDK-INTEGRATION_GUIDE_ko.md
│       ├── OID4VPSDKError.md
│       └── FormatterSDKError.md
└── source
    └── verifier-example-server
        ├── did-oid4vp-sdk-server
        │   └── libs/
        │       └── did-oid4vc-formatter-sdk-server-3.0.0.jar
        └── src
```

<br/>

Description of each folder and file:

| Name | Description |
|------|-------------|
| CHANGELOG.md | Version-specific changes for the project |
| CODE_OF_CONDUCT.md | Contributor code of conduct |
| CONTRIBUTING.md | Contribution guidelines and procedures |
| LICENSE | License |
| dependencies-license.md | License information for project dependencies |
| MAINTAINERS.md | Project maintainer guidelines |
| RELEASE-PROCESS.md | Release procedures for new versions |
| SECURITY.md | Security policy and vulnerability reporting |
| docs | Documentation |
| ┖ api | API and integration guide documents |
| source | SDK and example server source code projects |
| ┖ verifier-example-server | Verifier example server source code |
| &nbsp;&nbsp;&nbsp;┖ did-oid4vp-sdk-server | OID4VP SDK server source code |
| &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;┖ libs | Bundled SDK dependencies (includes did-oid4vc-formatter-sdk-server JAR) |
| &nbsp;&nbsp;&nbsp;┖ src | Example server application source code |

<br/>

## Installation and Operation Guide

For detailed instructions on OID4VP SDK server integration, please refer to the guide below:
- [OID4VP SDK Integration Guide](docs/api/OID4VP_SDK-INTEGRATION_GUIDE.md)

## API Reference

- **OID4VP SDK Server API**: Detailed reference for the OID4VP SDK server API endpoints and usage.
    - [OID4VP SDK Server API Reference](docs/api/OID4VP_SDK-SERVER_API.md)

## Error Codes

- **OID4VP SDK Errors**: Error codes and troubleshooting guide for the OID4VP SDK.
    - [OID4VP SDK Error Code Reference](docs/api/OID4VPSDKError.md)
- **Formatter SDK Errors**: Error codes and troubleshooting guide for the OID4VC Formatter SDK.
    - [Formatter SDK Error Code Reference](docs/api/FormatterSDKError.md)

## Change Log

The Change Log contains detailed records of version-specific changes and updates. You can find it here:
- [Change Log](./CHANGELOG.md)

## Contributing

For details on contribution procedures and code of conduct, please refer to [CONTRIBUTING.md](CONTRIBUTING.md) and [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md).

## License
[Apache 2.0](LICENSE)
