---
puppeteer:
    pdf:
        format: A4
        displayHeaderFooter: true
        landscape: false
        scale: 0.8
        margin:
            top: 1.2cm
            right: 1cm
            bottom: 1cm
            left: 1cm
---

OID4VP SDK Server API
==

- Subject: OID4VP SDK Server API
- Author: Suhyun Forten Lee
- Date: 2026-11-09
- Version: v3.0.0

| Version | Date | Changes |
|---------|------|---------|
| v1.0.0 | 2026-01-30 | Initial release |
| v1.0.0 | 2026-10-28 | Added the `encryption` configuration for encrypted responses (direct_post.jwt) |
| v3.0.0 | 2026-11-03 | Aligned the document version with the SDK version |
| v3.0.0 | 2026-11-09 | Documented all public APIs and corrected signatures |


<div style="page-break-after: always;"></div>

# Table of Contents
- [1. APIs](#1-apis)
    - [1.1 InitiationService](#11-initiationservice)
        - [1.1.1 initiateVerification](#111-initiateverification)
        - [1.1.2 buildRequestUriResponse](#112-buildrequesturiresponse)
        - [1.1.3 buildDirectResponse](#113-builddirectresponse)
        - [1.1.4 buildDCApiResponse](#114-builddcapiresponse)
        - [1.1.5 deepMerge](#115-deepmerge)
    - [1.2 AuthorizationService](#12-authorizationservice)
        - [1.2.1 getAuthorizationRequest (CompactSigner)](#121-getauthorizationrequest-compactsigner)
        - [1.2.2 getAuthorizationRequest (PrivateKey)](#122-getauthorizationrequest-privatekey)
        - [1.2.3 receiveResponse](#123-receiveresponse)
        - [1.2.4 getAuthorizationRequest (x5c)](#124-getauthorizationrequest-x5c)
        - [1.2.5 buildAuthorizationRequest](#125-buildauthorizationrequest)
        - [1.2.6 createSignedAuthorizationRequest (CompactSigner)](#126-createsignedauthorizationrequest-compactsigner)
        - [1.2.7 createSignedAuthorizationRequest (PrivateKey)](#127-createsignedauthorizationrequest-privatekey)
        - [1.2.8 createSignedAuthorizationRequestWithX5c](#128-createsignedauthorizationrequestwithx5c)
        - [1.2.9 isX509SanDns](#129-isx509sandns)
        - [1.2.10 isSessionExpired](#1210-issessionexpired)
    - [1.3 VPTokenVerifier](#13-vptokenverifier)
        - [1.3.1 verifyVerifiablePresentation](#131-verifyverifiablepresentation)
        - [1.3.2 validateSignature](#132-validatesignature)
        - [1.3.3 validatePresentationBinding](#133-validatepresentationbinding)
        - [1.3.4 extractIssuerIdentifier](#134-extractissueridentifier)
        - [1.3.5 extractHolderIdentifier](#135-extractholderidentifier)
    - [1.4 DCQLCredentialMatcher](#14-dcqlcredentialmatcher)
        - [1.4.1 parseCredential](#141-parsecredential)
        - [1.4.2 matchesFormat](#142-matchesformat)
        - [1.4.3 matchesMetadata](#143-matchesmetadata)
        - [1.4.4 matchesTrustedAuthorities](#144-matchestrustedauthorities)
        - [1.4.5 extractMatchingClaimNames](#145-extractmatchingclaimnames)
        - [1.4.6 validateCredentialSetsSatisfied](#146-validatecredentialsetssatisfied)
        - [1.4.7 verifyClaimConstraints](#147-verifyclaimconstraints)
    - [1.5 OID4VPHelperService](#15-oid4vphelperservice)
        - [1.5.1 createErrorResponse](#151-createerrorresponse)
        - [1.5.2 isEmptyParam](#152-isemptyparam)
        - [1.5.3 areBothParamsMissing](#153-arebothparamsmissing)
        - [1.5.4 areBothParamsProvided](#154-arebothparamsprovided)
        - [1.5.5 requiresResponseUri](#155-requiresresponseuri)
        - [1.5.6 resolveStateByTransactionId](#156-resolvestatebytransactionid)
        - [1.5.7 compactJsonString](#157-compactjsonstring)
        - [1.5.8 generateSecureState](#158-generatesecurestate)
        - [1.5.9 validateStateEntropy](#159-validatestateentropy)
        - [1.5.10 encodeValue](#1510-encodevalue)
        - [1.5.11 parseVPToken](#1511-parsevptoken)
        - [1.5.12 findVerifier](#1512-findverifier)
        - [1.5.13 extractIssuerIdentifier](#1513-extractissueridentifier)
        - [1.5.14 extractHolderIdentifier](#1514-extractholderidentifier)
        - [1.5.15 extractAllIssuerIdentifiers](#1515-extractallissueridentifiers)
        - [1.5.16 extractAllHolderIdentifiers](#1516-extractallholderidentifiers)
        - [1.5.17 convertToString](#1517-converttostring)
        - [1.5.18 convertValidationResult](#1518-convertvalidationresult)
        - [1.5.19 handleVPToken](#1519-handlevptoken)
        - [1.5.20 isSessionExpired](#1520-issessionexpired)
        - [1.5.21 processVPTokenWithDCQL](#1521-processvptokenwithdcql)
        - [1.5.22 parseDcqlQuery](#1522-parsedcqlquery)
        - [1.5.23 validateDcqlCredentialId](#1523-validatedcqlcredentialid)
    - [1.6 ScopeToDCQLMapperService](#16-scopetodcqlmapperservice)
        - [1.6.1 init](#161-init)
        - [1.6.2 getScopeMappings](#162-getscopemappings)
        - [1.6.3 reloadMappings](#163-reloadmappings)
        - [1.6.4 clearCache](#164-clearcache)
        - [1.6.5 scopeToDCQL](#165-scopetodcql)
        - [1.6.6 saveScopeMapping](#166-savescopemapping)
        - [1.6.7 deleteScopeMapping](#167-deletescopemapping)
        - [1.6.8 setEnabled](#168-setenabled)
        - [1.6.9 mergeDCQLQueries](#169-mergedcqlqueries)
        - [1.6.10 validateUniqueIdentifiers](#1610-validateuniqueidentifiers)
        - [1.6.11 getAllScopeMappings](#1611-getallscopemappings)
        - [1.6.12 getScopeMappingById](#1612-getscopemappingbyid)
        - [1.6.13 createScopeMapping](#1613-createscopemapping)
        - [1.6.14 updateScopeMappingById](#1614-updatescopemappingbyid)
        - [1.6.15 deleteScopeMappingById](#1615-deletescopemappingbyid)
        - [1.6.16 toggleEnabledById](#1616-toggleenabledbyid)
        - [1.6.17 validateDcqlQueryJson](#1617-validatedcqlqueryjson)
    - [1.7 VerifierConfigService](#17-verifierconfigservice)
        - [1.7.1 init](#171-init)
        - [1.7.2 getOID4VPConfig](#172-getoid4vpconfig)
        - [1.7.3 reloadConfig](#173-reloadconfig)
        - [1.7.4 clearCache](#174-clearcache)
        - [1.7.5 saveOID4VPConfig](#175-saveoid4vpconfig)
    - [1.8 ConfigService](#18-configservice)
        - [1.8.1 getAllConfigs](#181-getallconfigs)
        - [1.8.2 getConfigById](#182-getconfigbyid)
        - [1.8.3 createConfig](#183-createconfig)
        - [1.8.4 updateConfig](#184-updateconfig)
        - [1.8.5 deleteConfig](#185-deleteconfig)
        - [1.8.6 validateConfig](#186-validateconfig)
        - [1.8.7 validateConfigJson](#187-validateconfigjson)
    - [1.9 ClientMetadataService](#19-clientmetadataservice)
        - [1.9.1 createClientMetadata](#191-createclientmetadata)
        - [1.9.2 getVpFormatsSupported](#192-getvpformatssupported)
    - [1.10 SPHelperService](#110-sphelperservice)
        - [1.10.1 getDecryptedVPToken](#1101-getdecryptedvptoken)
        - [1.10.2 getDecryptedVPTokenWithParsedClaims](#1102-getdecryptedvptokenwithparsedclaims)
        - [1.10.3 getSessionStatus](#1103-getsessionstatus)
    - [1.11 DCQLQueryValidator](#111-dcqlqueryvalidator)
        - [1.11.1 validate](#1111-validate)
    - [1.12 CredentialAdapterRegistry](#112-credentialadapterregistry)
        - [1.12.1 getInstance](#1121-getinstance)
        - [1.12.2 registerAdapter](#1122-registeradapter)
        - [1.12.3 findAdapter](#1123-findadapter)
        - [1.12.4 detectAdapter](#1124-detectadapter)
        - [1.12.5 getAllSupportedFormats](#1125-getallsupportedformats)
        - [1.12.6 isFormatSupported](#1126-isformatsupported)
        - [1.12.7 getAllAdapters](#1127-getalladapters)
    - [1.13 VPTokenEncryptor](#113-vptokenencryptor)
        - [1.13.1 VPTokenEncryptor](#1131-vptokenencryptor)
        - [1.13.2 encrypt](#1132-encrypt)
        - [1.13.3 decrypt](#1133-decrypt)
        - [1.13.4 generateKey](#1134-generatekey)
    - [1.14 JweResponseDecryptor](#114-jweresponsedecryptor)
        - [1.14.1 parseHeader](#1141-parseheader)
        - [1.14.2 decrypt](#1142-decrypt)
    - [1.15 SignedJWT](#115-signedjwt)
        - [1.15.1 SignedJWT](#1151-signedjwt)
        - [1.15.2 sign](#1152-sign)
        - [1.15.3 serialize](#1153-serialize)
    - [1.16 OID4VPRepositoryAutoConfiguration](#116-oid4vprepositoryautoconfiguration)
- [2. Interfaces](#2-interfaces)
    - [2.1 CompactSigner](#21-compactsigner)
    - [2.2 SessionRepository](#22-sessionrepository)
    - [2.3 CredentialAdapter](#23-credentialadapter)
    - [2.4 JWSSigner](#24-jwssigner)
    - [2.5 OID4VPRepository](#25-oid4vprepository)
    - [2.6 DCQLScopeMappingRepository](#26-dcqlscopemappingrepository)
- [3. Data Classes](#3-data-classes)
    - [3.1 ServiceResult](#31-serviceresult)
    - [3.2 VerificationSession](#32-verificationsession)
    - [3.3 VerificationConfig](#33-verificationconfig)
    - [3.4 DCQLQuery](#34-dcqlquery)
    - [3.5 ParsedCredential](#35-parsedcredential)
    - [3.6 OID4VPConfig](#36-oid4vpconfig)
    - [3.7 DCQLResult](#37-dcqlresult)
    - [3.8 DCQLScopeMappingDto](#38-dcqlscopemappingdto)
    - [3.9 OID4VPConfigDto](#39-oid4vpconfigdto)
    - [3.10 ClientMetadata](#310-clientmetadata)
- [4. Auxiliary Utilities](#4-auxiliary-utilities)
    - [4.1 MultibaseUtils](#41-multibaseutils)
    - [4.2 JwkUtils](#42-jwkutils)
    - [4.3 DCQLPathProcessor](#43-dcqlpathprocessor)
    - [4.4 ClaimMatchingHelper](#44-claimmatchinghelper)
    - [4.5 RequestObjectBuilder](#45-requestobjectbuilder)

<div style="page-break-after: always;"></div>

## Overview

This document defines the Server SDK API for implementing the **OpenID for Verifiable Presentations (OID4VP)** protocol.
It enables Verifier server developers to easily implement VP (Verifiable Presentation) verification functionality.

> The `com.example` classes under `source/verifier-example-server/src` belong to the example verifier application (the root Gradle project). They are not packaged in the SDK jar (`did-oid4vp-sdk-server` subproject) and are not covered by this document.

### Key Features
- Authorization Request creation and signing (RFC9101 JAR support)
- DCQL (Digital Credentials Query Language) based Credential requests
- VP Token reception and verification (multi-format support including SD-JWT, mDoc, OpenDID VC)
- Session management and state tracking

### Spring Integration
- The services are Spring beans (`@Service`, `@Component`) under `org.omnione.did.oid4vc`, and the SDK jar registers no auto-configuration. Include `org.omnione.did` in component scanning (for example `@ComponentScan({"org.example.verifier", "org.omnione.did"})`) so that the services, `OID4VPRepositoryAutoConfiguration` (1.16) and the formatter SDK `VPTokenVerifier` beans are registered. An `ObjectMapper` bean is also required (Spring Boot provides one).
- Before startup, `OID4VPRepository` must hold a record of type `OID4VP` with the `OID4VPConfig` JSON, including `crypto.vpTokenEncryptionKey`. Otherwise `VerifierConfigService` or `VPTokenEncryptor` fails during bean creation.

<br>

<div style="page-break-after: always;"></div>

# 1. APIs

## 1.1 InitiationService

### 1.1.1 initiateVerification

### Class Name
`InitiationService`

### Function Name
`initiateVerification`

### Function Introduction
`Initializes an OID4VP verification request. Resolves the DCQL query (directly or from scope), validates it, creates a VerificationSession and returns the Authorization Request information.`

- On success, `data` always contains `transaction_id`, `request_id`, `state`, `nonce`, `response_mode`, `dcql_validated`, `credential_count`, `query_source` (`direct` or `scope`), `use_request_uri`, `client_id` and `client_metadata`. When a scope was used it also contains `scope` and `mapped_dcql`.
- Mode-specific keys: `dc_api_request` and `method=dc_api` for `dc_api`; `authorization_request_uri`, `request_uri` and `method=by_reference` when useRequestUri is true; `authorization_request_uri`, `request_uri` and `method=by_value` otherwise.
- Failures are returned, not thrown: 400 `invalid_request` (both parameters empty, invalid DCQL JSON, DCQLQueryValidator errors), 400 `invalid_scope` (no mapping), 500 `server_error`. `OID4VPException` is thrown only when several scopes are merged and their credential or claim IDs collide.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| dcqlQuery | String | DCQL query JSON string | O | Used when scope is empty. If both are given, scope takes precedence |
| scope | String | Space-separated scope values mapped by ScopeToDCQLMapperService | O | At least one of dcqlQuery and scope is required |
| responseMode | String | Response mode (direct_post, direct_post.jwt, fragment, dc_api, etc.) | M | Stored in the session as is; not validated |
| clientMetadata | String | Client metadata JSON object deep-merged over the default client metadata | O | Invalid JSON is discarded with a warning log |
| useRequestUri | boolean | true: by_reference (request_uri), false: by_value | M | Ignored when responseMode is dc_api |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| ServiceResult\<Map\<String, Object\>\> | Initialization result | M | [Link](#31-serviceresult) |

### Function Declaration

```java
ServiceResult<Map<String, Object>> initiateVerification(
    String dcqlQuery,
    String scope,
    String responseMode,
    String clientMetadata,
    boolean useRequestUri) throws OID4VPException
```

### Function Usage
```java
@Autowired
private InitiationService initiationService;

// Initialize with DCQL query
String dcqlQuery = "{\"credentials\":[{\"id\":\"my_credential\",\"format\":\"dc+sd-jwt\"}]}";
ServiceResult<Map<String, Object>> result = initiationService.initiateVerification(
    dcqlQuery,
    null,
    "direct_post",
    null,
    true
);

if (result.isSuccess()) {
    Map<String, Object> data = result.getData();
    String authRequestUri = (String) data.get("authorization_request_uri");
    String transactionId = (String) data.get("transaction_id");
}
```

<br>

### 1.1.2 buildRequestUriResponse

### Class Name
`InitiationService`

### Function Name
`buildRequestUriResponse`

### Function Introduction
`Puts the by_reference (request_uri) Authorization Request information into the response map.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| response | Map\<String, Object\> | Map to fill | M | Modified in place |
| requestId | String | Request identifier of the session | M |  |
| responseMode | String | Response mode | O | Not used |
| config | OID4VPConfig | Verifier configuration | M | [Link](#36-oid4vpconfig) |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void buildRequestUriResponse(Map<String, Object> response, String requestId, String responseMode, OID4VPConfig config)
```

### Function Usage
```java
Map<String, Object> response = new LinkedHashMap<>();
initiationService.buildRequestUriResponse(response, requestId, "direct_post", verifierConfigService.getOID4VPConfig());
// response: authorization_request_uri = invocationScheme + "?request_uri=...&client_id=..."
//           request_uri = config.getRequestUrl() + "/" + requestId, method = "by_reference"
```

<br>

### 1.1.3 buildDirectResponse

### Class Name
`InitiationService`

### Function Name
`buildDirectResponse`

### Function Introduction
`Puts the by_value Authorization Request URI, which carries all request parameters in the query string, into the response map.`

The URI contains response_type, client_id, response_mode, nonce, state, response_uri or redirect_uri, dcql_query and client_metadata, each URL-encoded. The `request_uri` value put in the map is built as baseUrl + getRequestUrl() + "/" + requestId, so baseUrl appears twice.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| response | Map\<String, Object\> | Map to fill | M | Modified in place |
| requestId | String | Request identifier | M |  |
| responseMode | String | Response mode | M | direct_post, direct_post.jwt: response_uri. fragment: redirect_uri = fragment callback URL. Others: redirect_uri = response URL |
| nonce | String | Nonce | M |  |
| state | String | State | M |  |
| parsedDcqlQuery | String | DCQL query JSON | M | Compacted before encoding |
| mergedClientMetadataJson | String | Merged client metadata JSON | O | "{}" if null |
| config | OID4VPConfig | Verifier configuration | M | [Link](#36-oid4vpconfig) |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void buildDirectResponse(Map<String, Object> response, String requestId,
    String responseMode, String nonce, String state, String parsedDcqlQuery,
    String mergedClientMetadataJson, OID4VPConfig config)
```

### Function Usage
```java
Map<String, Object> response = new LinkedHashMap<>();
initiationService.buildDirectResponse(response, requestId, "direct_post", nonce, state,
    dcqlQueryJson, null, verifierConfigService.getOID4VPConfig());
String authRequestUri = (String) response.get("authorization_request_uri"); // method = "by_value"
```

<br>

### 1.1.4 buildDCApiResponse

### Class Name
`InitiationService`

### Function Name
`buildDCApiResponse`

### Function Introduction
`Puts the unsigned Digital Credentials API request object (OID4VP Appendix A.3.1) into the response map.`

`dc_api_request` contains response_type=vp_token, response_mode=dc_api, dcql_query and client_metadata. client_id, nonce, state and response_uri are not included. `method` is set to dc_api.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| response | Map\<String, Object\> | Map to fill | M | Modified in place |
| nonce | String | Nonce | O | Not included in the request |
| state | String | State | O | Not included in the request |
| parsedDcqlQuery | String | DCQL query JSON | M | Added as an object; as a string if parsing fails |
| mergedClientMetadataJson | String | Merged client metadata JSON | O | Omitted if null or blank |
| config | OID4VPConfig | Verifier configuration | O | Not used |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void buildDCApiResponse(Map<String, Object> response, String nonce, String state,
    String parsedDcqlQuery, String mergedClientMetadataJson, OID4VPConfig config)
```

### Function Usage
```java
Map<String, Object> response = new LinkedHashMap<>();
initiationService.buildDCApiResponse(response, nonce, state, dcqlQueryJson, clientMetadataJson,
    verifierConfigService.getOID4VPConfig());
Map<String, Object> dcApiRequest = (Map<String, Object>) response.get("dc_api_request");
// pass dcApiRequest to navigator.credentials.get() in the browser
```

<br>

### 1.1.5 deepMerge

### Class Name
`InitiationService`

### Function Name
`deepMerge`

### Function Introduction
`Deep-merges source into target. Nested maps are merged recursively; any other value in source overwrites the value in target.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| target | Map\<String, Object\> | Map to merge into | M | Modified in place; must be mutable |
| source | Map\<String, Object\> | Map to merge from | M | NullPointerException if null |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void deepMerge(Map<String, Object> target, Map<String, Object> source)
```

### Function Usage
```java
Map<String, Object> target = new LinkedHashMap<>(Map.of("client_name", "Verifier"));
Map<String, Object> source = Map.of("callback_url", "https://verifier.example.org/done");
initiationService.deepMerge(target, source);
// target: {client_name=Verifier, callback_url=https://verifier.example.org/done}
```

<br>

## 1.2 AuthorizationService

### 1.2.1 getAuthorizationRequest (CompactSigner)

### Class Name
`AuthorizationService`

### Function Name
`getAuthorizationRequest`

### Function Introduction
`Generates an RFC9101 compliant JWS (ES256) Authorization Request for the session identified by requestId, signing through CompactSigner.`

- Looks up the session by requestId. Returns 404 `invalid_request_uri` if the session does not exist or has expired, and 400 `invalid_request_uri` if the request_uri was already fetched (one-time use).
- On success, sets `requestUriFetchedAt`, changes the session status to REQUEST_FETCHED and saves the session. The result content type is `application/oauth-authz-req+jwt`.
- Signing failures return 500 `invalid_request`; JSON processing failures return 500 `processing_error`.
- JWS header: `alg=ES256`, `typ=oauth-authz-req+jwt`, `kid=verificationMethod`, `jwk` (built from publicKeyMultibase, with `kid=verificationMethod`). The payload gets an `iat` claim.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| requestId | String | Request identifier (request_uri path value) | M |  |
| compactSigner | CompactSigner | Signing interface | M | [Link](#21-compactsigner). Receives the fragment of verificationMethod as keyId |
| verificationMethod | String | DID URL of the signing key, including the fragment | M | Must contain "#". Used as JWS kid; the part after "#" is the key ID |
| publicKeyMultibase | String | Multibase-encoded compressed P-256 public key of the signing key | M | "z" (base58btc) or "m" (base64). Used for the jwk header |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| ServiceResult\<String\> | JWS string | M | Content-Type: application/oauth-authz-req+jwt |

### Function Declaration

```java
ServiceResult<String> getAuthorizationRequest(
    String requestId,
    CompactSigner compactSigner,
    String verificationMethod,
    String publicKeyMultibase)
```

### Function Usage
```java
@Autowired
private AuthorizationService authorizationService;

PrivateKey signingKey = ...; // P-256 private key of the "assert" key, managed by the application
CompactSigner signer = (keyId, hash) -> {
    Signature sig = Signature.getInstance("NONEwithECDSA"); // hash is already SHA-256
    sig.initSign(signingKey);
    sig.update(hash);
    return sig.sign();
};

ServiceResult<String> result = authorizationService.getAuthorizationRequest(
    requestId,
    signer,
    "did:example:verifier?versionId=1#assert",
    "zPublicKeyMultibase..."
);

if (result.isSuccess()) {
    String jws = result.getData();
    // Return JWS with result.getContentType()
}
```

<br>

### 1.2.2 getAuthorizationRequest (PrivateKey)

### Class Name
`AuthorizationService`

### Function Name
`getAuthorizationRequest`

### Function Introduction
`Generates an RFC9101 compliant JWS (ES256) Authorization Request using a PrivateKey directly.`

- Looks up the session by requestId. Returns 404 `invalid_request_uri` if the session does not exist or has expired, and 400 `invalid_request_uri` if the request_uri was already fetched (one-time use).
- On success, sets `requestUriFetchedAt`, changes the session status to REQUEST_FETCHED and saves the session. The result content type is `application/oauth-authz-req+jwt`.
- Signing failures return 500 `invalid_request`; JSON processing failures return 500 `processing_error`.
- JWS header: `alg=ES256`, `typ=oauth-authz-req+jwt`, `kid=verificationMethod`, `jwk` (built from publicKeyMultibase). Unlike 1.2.1, `jwk.kid` is only the part after "#".

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| requestId | String | Request identifier | M |  |
| privateKey | PrivateKey | Private key for signing | M | EC P-256 key (alg is fixed to ES256) |
| verificationMethod | String | DID URL of the signing key, including the fragment | M | Must contain "#". Used as JWS kid; the part after "#" is the key ID |
| publicKeyMultibase | String | Multibase-encoded compressed P-256 public key of the signing key | M | "z" (base58btc) or "m" (base64). Used for the jwk header |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| ServiceResult\<String\> | JWS string | M | Content-Type: application/oauth-authz-req+jwt |

### Function Declaration

```java
ServiceResult<String> getAuthorizationRequest(
    String requestId,
    PrivateKey privateKey,
    String verificationMethod,
    String publicKeyMultibase)
```

### Function Usage
```java
PrivateKey privateKey = ...; // EC P-256
ServiceResult<String> result = authorizationService.getAuthorizationRequest(
    requestId,
    privateKey,
    "did:example:verifier?versionId=1#assert",
    "zPublicKeyMultibase..."
);
```

<br>

### 1.2.3 receiveResponse

### Class Name
`AuthorizationService`

### Function Name
`receiveResponse`

### Function Introduction
`Receives the Authorization Response from the Wallet. Returns the Wallet error if one is given, otherwise verifies the VP Token through OID4VPHelperService.handleVPToken.`

This overload passes no trusted root certificates, so x5c-based credentials fail unless `verification.skipX5cChainValidation` is true. Use OID4VPHelperService.handleVPToken with trustedRoots for x5c-based credentials. Unexpected runtime errors return 500 `processing_error`.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token map (credential query ID → credentials) | O | Result of parseVPToken. 400 invalid_request if null or empty |
| issuerPublicKeys | List\<String\> | List of Base64 encoded issuer public keys | M | One per kid-based credential, in flat order |
| holderPublicKeys | List\<String\> | List of Base64 encoded holder public keys | O | Can be null |
| state | String | State parameter | M |  |
| error | String | Error code | O | If not null, returned as a 400 result |
| errorDescription | String | Error description | O | HTML-escaped in the result |
| httpMethod | String | HTTP method | M | Used for logging only |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| ServiceResult\<Map\<String, Object\>\> | Verification result | M | See 1.5.21 |

### Function Declaration

```java
ServiceResult<Map<String, Object>> receiveResponse(
    Map<String, List<Object>> vpTokenMap,
    List<String> issuerPublicKeys,
    List<String> holderPublicKeys,
    String state,
    String error,
    String errorDescription,
    String httpMethod)
```

### Function Usage
```java
Map<String, List<Object>> vpTokenMap = oid4VPHelperService.parseVPToken(vpTokenJson);
ServiceResult<Map<String, Object>> result = authorizationService.receiveResponse(
    vpTokenMap, issuerPublicKeys, holderPublicKeys, state, null, null, "POST");

if (result.isSuccess()) {
    Object redirectUri = result.getData().get("redirect_uri"); // present only when callback_url is set
}
```

<br>

### 1.2.4 getAuthorizationRequest (x5c)

### Class Name
`AuthorizationService`

### Function Name
`getAuthorizationRequest`

### Function Introduction
`Generates an RFC9101 compliant JWS (ES256) Authorization Request whose header carries an x5c certificate chain instead of kid and jwk. Used with the x509_san_dns client ID scheme.`

- Looks up the session by requestId. Returns 404 `invalid_request_uri` if the session does not exist or has expired, and 400 `invalid_request_uri` if the request_uri was already fetched (one-time use).
- On success, sets `requestUriFetchedAt`, changes the session status to REQUEST_FETCHED and saves the session. The result content type is `application/oauth-authz-req+jwt`.
- Signing failures return 500 `invalid_request`; JSON processing failures return 500 `processing_error`.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| requestId | String | Request identifier | M |  |
| privateKey | PrivateKey | Private key of the leaf certificate | M | EC P-256 key |
| x5cCertChain | List\<String\> | Certificate chain, leaf first, Base64 DER | M | Put into the header as is; not validated |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| ServiceResult\<String\> | JWS string | M | Content-Type: application/oauth-authz-req+jwt |

### Function Declaration

```java
ServiceResult<String> getAuthorizationRequest(
    String requestId,
    PrivateKey privateKey,
    List<String> x5cCertChain)
```

### Function Usage
```java
if (authorizationService.isX509SanDns()) {
    List<String> x5c = List.of(leafCertBase64Der);
    ServiceResult<String> result = authorizationService.getAuthorizationRequest(requestId, privateKey, x5c);
}
```

<br>

### 1.2.5 buildAuthorizationRequest

### Class Name
`AuthorizationService`

### Function Name
`buildAuthorizationRequest`

### Function Introduction
`Builds the Authorization Request parameter map from a session. Does not check expiry, sign or change the session.`

response_uri is used for direct_post, direct_post.jwt and dc_api; redirect_uri is the fragment callback URL for fragment and the response URL otherwise. client_metadata is the session's merged metadata, or the default metadata from ClientMetadataService if the session has none. JsonProcessingException is thrown if the stored DCQL query or client metadata is not valid JSON.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| session | VerificationSession | Verification session | M | [Link](#32-verificationsession) |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Authorization Request parameters | M | response_type, client_id, response_mode, nonce, state, response_uri or redirect_uri, dcql_query, client_metadata |

### Function Declaration

```java
Map<String, Object> buildAuthorizationRequest(VerificationSession session) throws JsonProcessingException
```

### Function Usage
```java
VerificationSession session = sessionRepository.findByRequestId(requestId).orElseThrow();
Map<String, Object> authRequest = authorizationService.buildAuthorizationRequest(session);
```

<br>

### 1.2.6 createSignedAuthorizationRequest (CompactSigner)

### Class Name
`AuthorizationService`

### Function Name
`createSignedAuthorizationRequest`

### Function Introduction
`Signs Authorization Request parameters into an RFC9101 Request Object (JWS, ES256) using CompactSigner.`

Any failure (null signer or key, verificationMethod without "#", invalid public key, signing error) is thrown as OID4VPException with ERR_CODE_AUTH_SIGN_FAILED. An `iat` claim (seconds) is added to a copy of authRequest.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| authRequest | Map\<String, Object\> | Authorization Request parameters | M | Result of buildAuthorizationRequest; not modified |
| compactSigner | CompactSigner | Signing interface | M | [Link](#21-compactsigner) |
| verificationMethod | String | DID URL of the signing key, including the fragment | M | Must contain "#". Used as JWS kid; the part after "#" is the key ID |
| publicKeyMultibase | String | Multibase-encoded compressed P-256 public key of the signing key | M | "z" (base58btc) or "m" (base64). Used for the jwk header |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | Compact JWS | M | Header as in 1.2.1 |

### Function Declaration

```java
String createSignedAuthorizationRequest(Map<String, Object> authRequest, CompactSigner compactSigner,
    String verificationMethod, String publicKeyMultibase) throws OID4VPException
```

### Function Usage
```java
Map<String, Object> authRequest = authorizationService.buildAuthorizationRequest(session);
String jws = authorizationService.createSignedAuthorizationRequest(
    authRequest, signer, "did:example:verifier?versionId=1#assert", publicKeyMultibase);
```

<br>

### 1.2.7 createSignedAuthorizationRequest (PrivateKey)

### Class Name
`AuthorizationService`

### Function Name
`createSignedAuthorizationRequest`

### Function Introduction
`Signs Authorization Request parameters into an RFC9101 Request Object (JWS, ES256) using a PrivateKey.`

Any failure (null signer or key, verificationMethod without "#", invalid public key, signing error) is thrown as OID4VPException with ERR_CODE_AUTH_SIGN_FAILED. An `iat` claim (seconds) is added to a copy of authRequest.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| authRequest | Map\<String, Object\> | Authorization Request parameters | M | Result of buildAuthorizationRequest; not modified |
| privateKey | PrivateKey | Private key for signing | M | EC P-256 key |
| verificationMethod | String | DID URL of the signing key, including the fragment | M | Must contain "#". Used as JWS kid; the part after "#" is the key ID |
| publicKeyMultibase | String | Multibase-encoded compressed P-256 public key of the signing key | M | "z" (base58btc) or "m" (base64). Used for the jwk header |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | Compact JWS | M | Header as in 1.2.2 |

### Function Declaration

```java
String createSignedAuthorizationRequest(Map<String, Object> authRequest, PrivateKey privateKey,
    String verificationMethod, String publicKeyMultibase) throws OID4VPException
```

### Function Usage
```java
String jws = authorizationService.createSignedAuthorizationRequest(
    authRequest, privateKey, "did:example:verifier?versionId=1#assert", publicKeyMultibase);
```

<br>

### 1.2.8 createSignedAuthorizationRequestWithX5c

### Class Name
`AuthorizationService`

### Function Name
`createSignedAuthorizationRequestWithX5c`

### Function Introduction
`Signs Authorization Request parameters into a JWS (ES256) whose header contains alg, typ and x5c.`

A null privateKey or a signing error is thrown as OID4VPException with ERR_CODE_AUTH_SIGN_FAILED.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| authRequest | Map\<String, Object\> | Authorization Request parameters | M | Result of buildAuthorizationRequest; not modified |
| privateKey | PrivateKey | Private key of the leaf certificate | M | EC P-256 key |
| x5cCertChain | List\<String\> | Certificate chain, leaf first, Base64 DER | M | Not validated |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | Compact JWS | M |  |

### Function Declaration

```java
String createSignedAuthorizationRequestWithX5c(Map<String, Object> authRequest, PrivateKey privateKey, List<String> x5cCertChain) throws OID4VPException
```

### Function Usage
```java
String jws = authorizationService.createSignedAuthorizationRequestWithX5c(authRequest, privateKey, x5cCertChain);
```

<br>

### 1.2.9 isX509SanDns

### Class Name
`AuthorizationService`

### Function Name
`isX509SanDns`

### Function Introduction
`Returns whether the configured client ID scheme (clientId.scheme) is x509_san_dns.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true if clientId.scheme is "x509_san_dns" | M |  |

### Function Declaration

```java
boolean isX509SanDns()
```

### Function Usage
```java
ServiceResult<String> result = authorizationService.isX509SanDns()
    ? authorizationService.getAuthorizationRequest(requestId, privateKey, x5cCertChain)
    : authorizationService.getAuthorizationRequest(requestId, signer, verificationMethod, publicKeyMultibase);
```

<br>

### 1.2.10 isSessionExpired

### Class Name
`AuthorizationService`

### Function Name
`isSessionExpired`

### Function Introduction
`Checks whether the session TTL (session.sessionTtl) has passed since createdAt. When it has, changes the status to EXPIRED, sets expiresAt and saves the session.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| session | VerificationSession | Verification session | M | createdAt must not be null |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true if expired | M | Has a side effect on the session and repository |

### Function Declaration

```java
boolean isSessionExpired(VerificationSession session)
```

### Function Usage
```java
if (authorizationService.isSessionExpired(session)) {
    // session.getStatus() is now "EXPIRED"
}
```

<br>

## 1.3 VPTokenVerifier

### 1.3.1 verifyVerifiablePresentation

### Interface Name
`VPTokenVerifier`

### Function Name
`verifyVerifiablePresentation`

### Function Introduction
`Performs complete verification of VP Token. Includes both signature verification and Presentation Binding verification.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | String | Credential string to verify | M | |
| verificationConfig | VerificationConfig | Verification configuration | M | [Link](#33-verificationconfig) |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | Verification success status | M | |

### Function Declaration

```java
boolean verifyVerifiablePresentation(String credential, VerificationConfig verificationConfig) 
    throws FormatterException
```

### Function Usage
```java
VPTokenVerifier verifier = new SDJWTVPVerifier(); // formatter SDK implementation

VerificationConfig config = VerificationConfig.builder()
    .issuerPublicKey("Base64EncodedIssuerPublicKey")
    .holderPublicKey("Base64EncodedHolderPublicKey")
    .clientId("did:web:verifier.example.com")
    .nonce("randomNonce123")
    .build();

boolean isValid = verifier.verifyVerifiablePresentation(sdJwtCredential, config);
```

<br>

### 1.3.2 validateSignature

### Interface Name
`VPTokenVerifier`

### Function Name
`validateSignature`

### Function Introduction
`Verifies only the cryptographic signature of Credential. Does not verify Presentation Binding.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | String | Credential string | M | |
| issuerPublicKey | String | Base64 encoded issuer compressed public key | M | |
| holderPublicKey | String | Base64 encoded holder compressed public key | O | Can be null |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | Signature validity | M | |

### Function Declaration

```java
boolean validateSignature(String credential, String issuerPublicKey, String holderPublicKey) 
    throws FormatterException
```

<br>

### 1.3.3 validatePresentationBinding

### Interface Name
`VPTokenVerifier`

### Function Name
`validatePresentationBinding`

### Function Introduction
`Verifies that Credential's Presentation Binding (aud, nonce) matches expected values.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | String | Credential string | M | |
| expectedClientId | String | Expected Client ID (aud) | M | |
| expectedNonce | String | Expected Nonce | M | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | Binding match status | M | |

### Function Declaration

```java
boolean validatePresentationBinding(String credential, String expectedClientId, String expectedNonce)
```

<br>

### 1.3.4 extractIssuerIdentifier

### Interface Name
`VPTokenVerifier`

### Function Name
`extractIssuerIdentifier`

### Function Introduction
`Extracts issuer identifier (kid or x5c) from Credential.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | String | Credential string | M | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| IdentifierResult | Identifier type and value | O | Can be null |

### Function Declaration

```java
IdentifierResult extractIssuerIdentifier(String credential) throws FormatterException
```

<br>

### 1.3.5 extractHolderIdentifier

### Interface Name
`VPTokenVerifier`

### Function Name
`extractHolderIdentifier`

### Function Introduction
`Extracts holder identifier (cnf.kid or cnf.x5c) from Credential.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | String | Credential string | M | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| IdentifierResult | Identifier type and value | O | null if no Key Binding |

### Function Declaration

```java
IdentifierResult extractHolderIdentifier(String credential) throws FormatterException
```

<br>

## 1.4 DCQLCredentialMatcher

### 1.4.1 parseCredential

### Class Name
`DCQLCredentialMatcher`

### Function Name
`parseCredential`

### Function Introduction
`Parses raw Credential string into ParsedCredential object.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| rawCredential | String | Raw Credential string | M | |
| format | String | Credential format | O | Auto-detect if null |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| ParsedCredential | Parsed Credential | M | [Link](#35-parsedcredential) |

### Function Declaration

```java
static ParsedCredential parseCredential(String rawCredential, String format) throws DCQLException
```

### Function Usage
```java
String sdJwtCredential = "eyJ...~eyJ...~...";
ParsedCredential parsed = DCQLCredentialMatcher.parseCredential(sdJwtCredential, "dc+sd-jwt");

Map<String, Object> claims = parsed.getAllClaims();
String vct = (String) parsed.getMetadataValue("vct");
```

<br>

### 1.4.2 matchesFormat

### Class Name
`DCQLCredentialMatcher`

### Function Name
`matchesFormat`

### Function Introduction
`Checks if the requested format is supported.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| requiredFormat | String | Requested format | O | Returns true if null |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | Support status | M | |

### Function Declaration

```java
static boolean matchesFormat(String requiredFormat)
```

<br>

### 1.4.3 matchesMetadata

### Class Name
`DCQLCredentialMatcher`

### Function Name
`matchesMetadata`

### Function Introduction
`Checks if Credential matches metadata requirements (vct_values, doctype, etc.).`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | ParsedCredential | Parsed Credential | M | |
| metadata | Map\<String, Object\> | Metadata requirements | O | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | Match status | M | |

### Function Declaration

```java
static boolean matchesMetadata(ParsedCredential credential, Map<String, Object> metadata)
```

<br>

### 1.4.4 matchesTrustedAuthorities

### Class Name
`DCQLCredentialMatcher`

### Function Name
`matchesTrustedAuthorities`

### Function Introduction
`Checks if the credential's issuer matches any of the trusted authorities. Delegates to the format-specific adapter.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | ParsedCredential | Parsed Credential | M | |
| trustedAuthorities | List\<DCQLQuery.TrustedAuthority\> | Trusted authority constraints | O | Returns true if null/empty |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | Match status | M | |

### Function Declaration

```java
static boolean matchesTrustedAuthorities(ParsedCredential credential,
    List<DCQLQuery.TrustedAuthority> trustedAuthorities)
```

<br>

### 1.4.5 extractMatchingClaimNames

### Class Name
`DCQLCredentialMatcher`

### Function Name
`extractMatchingClaimNames`

### Function Introduction
`Extracts matching claim names from Credential based on DCQL query. Delegates format-specific claim matching to the appropriate adapter (path-based for JSON formats, namespace+claim_name for mdoc).`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| dcqlQuery | DCQLQuery | DCQL query | M | [Link](#34-dcqlquery) |
| credential | ParsedCredential | Parsed Credential | M | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Set\<String\> | Set of matched claim names | M | For mdoc: "namespace.claimName" format |

### Function Declaration

```java
static Set<String> extractMatchingClaimNames(DCQLQuery dcqlQuery, ParsedCredential credential)
```

<br>

### 1.4.6 validateCredentialSetsSatisfied

### Class Name
`DCQLCredentialMatcher`

### Function Name
`validateCredentialSetsSatisfied`

### Function Introduction
`Validates that a set of presented credential IDs satisfies at least one option in each required credential_set.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credentialSets | List\<DCQLQuery.CredentialSet\> | credential_sets from DCQL query | O | Returns empty list if null |
| presentedCredentialIds | Set\<String\> | Set of credential IDs actually presented | M | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| List\<String\> | List of error messages; empty if valid | M | |

### Function Declaration

```java
static List<String> validateCredentialSetsSatisfied(
    List<DCQLQuery.CredentialSet> credentialSets,
    Set<String> presentedCredentialIds)
```

<br>

### 1.4.7 verifyClaimConstraints

### Class Name
`DCQLCredentialMatcher`

### Function Name
`verifyClaimConstraints`

### Function Introduction
`Checks each DCQL claim query against the credential through the format adapter. A claim query is satisfied when the adapter returns a non-empty match set for it. claim_sets is not evaluated.`

DCQLException (unchecked) is thrown if no adapter is registered for credential.getFormat().

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | ParsedCredential | Parsed Credential | M | [Link](#35-parsedcredential) |
| claimQueries | List\<DCQLQuery.ClaimQuery\> | Claim queries of a credential query | O | Returns null if null or empty |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | null if all claim queries are satisfied, otherwise a descriptor of the first unsatisfied one | O | "namespace.claimName", "path=[...]" or "id=..." |

### Function Declaration

```java
static String verifyClaimConstraints(ParsedCredential credential, List<DCQLQuery.ClaimQuery> claimQueries) throws DCQLException
```

### Function Usage
```java
ParsedCredential parsed = DCQLCredentialMatcher.parseCredential(sdJwtCredential, "dc+sd-jwt");
String failed = DCQLCredentialMatcher.verifyClaimConstraints(parsed, credentialQuery.getClaims());
if (failed != null) {
    // claim constraint not satisfied: failed
}
```

<br>

## 1.5 OID4VPHelperService

`OID4VPHelperService` is a Spring bean (`@Component`) that holds the VP Token verification flow and helper functions used by the other services. It needs `VPTokenVerifier` beans (formatter SDK), `SessionRepository`, `VPTokenEncryptor` and `VerifierConfigService`.

### Constants

| Constant | Value | Description |
|----------|-------|-------------|
| `RESPONSE_MODE_DIRECT_POST` | "direct_post" | Response mode |
| `RESPONSE_MODE_DIRECT_POST_JWT` | "direct_post.jwt" | Encrypted response mode |
| `RESPONSE_MODE_FRAGMENT` | "fragment" | Response mode |
| `RESPONSE_MODE_DC_API` | "dc_api" | Digital Credentials API response mode |
| `PARAM_STATE` | "state" | Parameter name |
| `PARAM_ERROR` | "error" | Parameter name |
| `PARAM_ERROR_DESCRIPTION` | "error_description" | Parameter name |
| `SESSION_STATUS_CREATED` | "CREATED" | Session created by initiateVerification |
| `SESSION_STATUS_REQUEST_FETCHED` | "REQUEST_FETCHED" | request_uri fetched by the Wallet |
| `SESSION_STATUS_COMPLETED` | "COMPLETED" | VP Token verified |
| `SESSION_STATUS_FAILED` | "FAILED" | VP Token verification failed |
| `SESSION_STATUS_EXPIRED` | "EXPIRED" | Session TTL exceeded |

### 1.5.1 createErrorResponse

### Class Name
`OID4VPHelperService`

### Function Name
`createErrorResponse`

### Function Introduction
`Creates an OAuth-style error map with error and error_description.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| errorCode | String | Error code | M | Must not be null |
| errorDescription | String | Error description | M | Must not be null |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Immutable map {error, error_description} | M | NullPointerException if an argument is null |

### Function Declaration

```java
static Map<String, Object> createErrorResponse(String errorCode, String errorDescription)
```

### Function Usage
```java
Map<String, Object> body = OID4VPHelperService.createErrorResponse("invalid_request", "state is required");
```

<br>

### 1.5.2 isEmptyParam

### Class Name
`OID4VPHelperService`

### Function Name
`isEmptyParam`

### Function Introduction
`Returns whether a parameter is null or blank.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| param | String | Value to check | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true if null or blank | M |  |

### Function Declaration

```java
static boolean isEmptyParam(String param)
```

### Function Usage
```java
boolean empty = OID4VPHelperService.isEmptyParam(scope);
```

<br>

### 1.5.3 areBothParamsMissing

### Class Name
`OID4VPHelperService`

### Function Name
`areBothParamsMissing`

### Function Introduction
`Returns whether both dcql_query and scope are empty.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| dcql_query | String | DCQL query JSON | O |  |
| scope | String | Scope | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true if both are null or blank | M |  |

### Function Declaration

```java
static boolean areBothParamsMissing(String dcql_query, String scope)
```

### Function Usage
```java
if (OID4VPHelperService.areBothParamsMissing(dcqlQuery, scope)) { /* reject */ }
```

<br>

### 1.5.4 areBothParamsProvided

### Class Name
`OID4VPHelperService`

### Function Name
`areBothParamsProvided`

### Function Introduction
`Returns whether both dcql_query and scope are given.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| dcql_query | String | DCQL query JSON | O |  |
| scope | String | Scope | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true if both are non-blank | M | InitiationService does not reject this case; scope takes precedence |

### Function Declaration

```java
static boolean areBothParamsProvided(String dcql_query, String scope)
```

### Function Usage
```java
if (OID4VPHelperService.areBothParamsProvided(dcqlQuery, scope)) { /* reject if the application requires one of them */ }
```

<br>

### 1.5.5 requiresResponseUri

### Class Name
`OID4VPHelperService`

### Function Name
`requiresResponseUri`

### Function Introduction
`Returns whether the response mode uses response_uri (direct_post, direct_post.jwt).`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| responseMode | String | Response mode | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true for direct_post and direct_post.jwt | M | dc_api returns false |

### Function Declaration

```java
static boolean requiresResponseUri(String responseMode)
```

### Function Usage
```java
boolean useResponseUri = OID4VPHelperService.requiresResponseUri("direct_post.jwt"); // true
```

<br>

### 1.5.6 resolveStateByTransactionId

### Class Name
`OID4VPHelperService`

### Function Name
`resolveStateByTransactionId`

### Function Introduction
`Finds the state of the session with the given transaction ID. Used by the DC API flow, where the response does not carry state.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| transactionId | String | Transaction identifier | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | State of the session | O | null if no session is found |

### Function Declaration

```java
String resolveStateByTransactionId(String transactionId)
```

### Function Usage
```java
String state = oid4VPHelperService.resolveStateByTransactionId(transactionId);
ServiceResult<Map<String, Object>> result = oid4VPHelperService.handleVPToken(
    vpTokenMap, issuerPublicKeys, holderPublicKeys, state);
```

<br>

### 1.5.7 compactJsonString

### Class Name
`OID4VPHelperService`

### Function Name
`compactJsonString`

### Function Introduction
`Re-serializes a JSON string without whitespace.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| jsonString | String | JSON string | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | Compact JSON | O | Input returned unchanged if null, blank or not valid JSON |

### Function Declaration

```java
String compactJsonString(String jsonString)
```

### Function Usage
```java
String compact = oid4VPHelperService.compactJsonString("{ \"credentials\": [] }"); // {"credentials":[]}
```

<br>

### 1.5.8 generateSecureState

### Class Name
`OID4VPHelperService`

### Function Name
`generateSecureState`

### Function Introduction
`Generates a state value from 16 random bytes (SecureRandom), encoded as Base64URL without padding (22 characters, 128 bits).`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | State value | M |  |

### Function Declaration

```java
String generateSecureState()
```

### Function Usage
```java
String state = oid4VPHelperService.generateSecureState();
```

<br>

### 1.5.9 validateStateEntropy

### Class Name
`OID4VPHelperService`

### Function Name
`validateStateEntropy`

### Function Introduction
`Checks that a state value is at least 22 characters long.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| state | String | State value | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | false if null, blank or shorter than 22 characters | M | handleVPToken only logs a warning on false |

### Function Declaration

```java
boolean validateStateEntropy(String state)
```

### Function Usage
```java
boolean strong = oid4VPHelperService.validateStateEntropy(state);
```

<br>

### 1.5.10 encodeValue

### Class Name
`OID4VPHelperService`

### Function Name
`encodeValue`

### Function Introduction
`URL-encodes a value with UTF-8 (application/x-www-form-urlencoded, so a space becomes "+").`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| value | String | Value to encode | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | Encoded value | O | null or empty input is returned as is |

### Function Declaration

```java
String encodeValue(String value)
```

### Function Usage
```java
String encoded = oid4VPHelperService.encodeValue("https://verifier.example.org/oid4vp/response");
```

<br>

### 1.5.11 parseVPToken

### Class Name
`OID4VPHelperService`

### Function Name
`parseVPToken`

### Function Introduction
`Parses the vp_token JSON object (credential query ID → array of credentials) into an ordered map. Credentials can be strings (SD-JWT, mdoc) or JSON objects (OpenDID VP).`

Throws OID4VPException with ERR_CODE_VP_TOKEN_NULL if the input is null or blank, and ERR_CODE_VP_TOKEN_PARSE_FAILED if it is not valid JSON or a value is not an array. The whole input is written to the INFO log.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| vpTokenJson | String | vp_token JSON string | M | Every value must be an array |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, List\<Object\>\> | LinkedHashMap in the order of the JSON | M |  |

### Function Declaration

```java
Map<String, List<Object>> parseVPToken(String vpTokenJson) throws OID4VPException
```

### Function Usage
```java
Map<String, List<Object>> vpTokenMap = oid4VPHelperService.parseVPToken(vpTokenJson);
```

<br>

### 1.5.12 findVerifier

### Class Name
`OID4VPHelperService`

### Function Name
`findVerifier`

### Function Introduction
`Returns the first registered VPTokenVerifier bean whose supports(credential) returns true.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | String | Credential string | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| VPTokenVerifier | Matching verifier | O | null if none matches |

### Function Declaration

```java
VPTokenVerifier findVerifier(String credential)
```

### Function Usage
```java
VPTokenVerifier verifier = oid4VPHelperService.findVerifier(credential);
String format = verifier != null ? verifier.getFormat() : null;
```

<br>

### 1.5.13 extractIssuerIdentifier

### Class Name
`OID4VPHelperService`

### Function Name
`extractIssuerIdentifier`

### Function Introduction
`Extracts the issuer identifier (kid or x5c) from a credential through the matching VPTokenVerifier.`

Throws OID4VPException with ERR_CODE_VP_INVALID_CREDENTIAL if credential is null or blank, ERR_CODE_VP_NO_VERIFIER_FOUND if no verifier supports it, and ERR_CODE_VP_TOKEN_PARSE_FAILED if the verifier throws FormatterException.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | String | Credential string | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| IdentifierResult | Identifier type and value (formatter SDK) | O | Can be null |

### Function Declaration

```java
IdentifierResult extractIssuerIdentifier(String credential) throws OID4VPException
```

### Function Usage
```java
IdentifierResult issuer = oid4VPHelperService.extractIssuerIdentifier(credential);
```

<br>

### 1.5.14 extractHolderIdentifier

### Class Name
`OID4VPHelperService`

### Function Name
`extractHolderIdentifier`

### Function Introduction
`Extracts the holder identifier (cnf.kid or cnf.x5c) from a credential through the matching VPTokenVerifier.`

Throws OID4VPException with ERR_CODE_VP_INVALID_CREDENTIAL if credential is null or blank, ERR_CODE_VP_NO_VERIFIER_FOUND if no verifier supports it, and ERR_CODE_VP_TOKEN_PARSE_FAILED if the verifier throws FormatterException.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credential | String | Credential string | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| IdentifierResult | Identifier type and value (formatter SDK) | O | null if there is no key binding |

### Function Declaration

```java
IdentifierResult extractHolderIdentifier(String credential) throws OID4VPException
```

### Function Usage
```java
IdentifierResult holder = oid4VPHelperService.extractHolderIdentifier(credential);
```

<br>

### 1.5.15 extractAllIssuerIdentifiers

### Class Name
`OID4VPHelperService`

### Function Name
`extractAllIssuerIdentifiers`

### Function Introduction
`Extracts the issuer identifier of every credential in the VP Token map, in flat order. Use the result to resolve the issuer public keys passed to handleVPToken.`

Credentials are visited in map order and then list order; non-string credentials are serialized with convertToString. Throws OID4VPException with ERR_CODE_VP_TOKEN_NULL if the map is null or empty, plus the errors of the single-credential method.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token map (credential query ID → credentials) | M | Result of parseVPToken |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| List\<IdentifierResult\> | Issuer identifiers in flat order | M | Elements can be null |

### Function Declaration

```java
List<IdentifierResult> extractAllIssuerIdentifiers(Map<String, List<Object>> vpTokenMap) throws OID4VPException
```

### Function Usage
```java
Map<String, List<Object>> vpTokenMap = oid4VPHelperService.parseVPToken(vpTokenJson);
List<IdentifierResult> issuers = oid4VPHelperService.extractAllIssuerIdentifiers(vpTokenMap);
for (IdentifierResult issuer : issuers) {
    // resolve the issuer public key from issuer.getValue() (e.g. DID URL) on the application side
}
```

<br>

### 1.5.16 extractAllHolderIdentifiers

### Class Name
`OID4VPHelperService`

### Function Name
`extractAllHolderIdentifiers`

### Function Introduction
`Extracts the holder identifier of every credential in the VP Token map, in flat order.`

Credentials are visited in map order and then list order; non-string credentials are serialized with convertToString. Throws OID4VPException with ERR_CODE_VP_TOKEN_NULL if the map is null or empty, plus the errors of the single-credential method.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token map (credential query ID → credentials) | M | Result of parseVPToken |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| List\<IdentifierResult\> | Holder identifiers in flat order | M | null for credentials without key binding |

### Function Declaration

```java
List<IdentifierResult> extractAllHolderIdentifiers(Map<String, List<Object>> vpTokenMap) throws OID4VPException
```

### Function Usage
```java
List<IdentifierResult> holders = oid4VPHelperService.extractAllHolderIdentifiers(vpTokenMap);
```

<br>

### 1.5.17 convertToString

### Class Name
`OID4VPHelperService`

### Function Name
`convertToString`

### Function Introduction
`Returns a String credential as is and serializes any other object (Map, etc.) to JSON.`

Throws OID4VPException with ERR_CODE_VP_INVALID_CREDENTIAL if JSON serialization fails.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| credentialObj | Object | Credential object | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | Credential string | M |  |

### Function Declaration

```java
String convertToString(Object credentialObj) throws OID4VPException
```

### Function Usage
```java
String credential = oid4VPHelperService.convertToString(vpTokenMap.get("my_credential").get(0));
```

<br>

### 1.5.18 convertValidationResult

### Class Name
`OID4VPHelperService`

### Function Name
`convertValidationResult`

### Function Introduction
`Converts a DCQLQueryValidator result into a DCQLResult with valid, success, message and credentialCount.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| validationResult | DCQLQueryValidator.ValidationResult | Validation result | M | [Link](#111-dcqlqueryvalidator) |
| dcqlQuery | DCQLQuery | Validated DCQL query | M | Must not be null |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| DCQLResult | Conversion result | M | [Link](#37-dcqlresult). data and credentialSetCount are not set |

### Function Declaration

```java
DCQLResult convertValidationResult(DCQLQueryValidator.ValidationResult validationResult, DCQLQuery dcqlQuery)
```

### Function Usage
```java
DCQLQueryValidator.ValidationResult validation = DCQLQueryValidator.validate(dcqlQuery);
DCQLResult result = oid4VPHelperService.convertValidationResult(validation, dcqlQuery);
```

<br>

### 1.5.19 handleVPToken

### Class Name
`OID4VPHelperService`

### Function Name
`handleVPToken`

### Function Introduction
`Finds the session by state, checks that it can accept a VP Token and verifies the VP Token with processVPTokenWithDCQL.`

Returns 400 with `invalid_session` (no session for state), `session_expired`, `session_already_completed`, `session_already_failed` or `invalid_session_state` (status other than CREATED or REQUEST_FETCHED) before verification. Unexpected runtime errors return 500 `processing_error`.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token map (credential query ID → credentials) | M | Result of parseVPToken |
| issuerPublicKeys | List\<String\> | Base64 encoded compressed issuer public keys | O | One per kid-based credential, in flat order |
| holderPublicKeys | List\<String\> | Base64 encoded compressed holder public keys | O | Same order; can be null |
| trustedRoots | List\<X509Certificate\> | Trusted root certificates for x5c-based credentials | O | 5-argument overload only. The 4-argument overload passes null |
| state | String | State parameter of the response | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| ServiceResult\<Map\<String, Object\>\> | Verification result | M | See 1.5.21 |

### Function Declaration

```java
ServiceResult<Map<String, Object>> handleVPToken(
    Map<String, List<Object>> vpTokenMap,
    List<String> issuerPublicKeys,
    List<String> holderPublicKeys,
    String state)

ServiceResult<Map<String, Object>> handleVPToken(
    Map<String, List<Object>> vpTokenMap,
    List<String> issuerPublicKeys,
    List<String> holderPublicKeys,
    List<X509Certificate> trustedRoots,
    String state)
```

### Function Usage
```java
Map<String, List<Object>> vpTokenMap = oid4VPHelperService.parseVPToken(vpTokenJson);
List<String> issuerPublicKeys = ...;      // resolved from extractAllIssuerIdentifiers
List<X509Certificate> trustedRoots = ...; // for x5c-based credentials, or null
ServiceResult<Map<String, Object>> result = oid4VPHelperService.handleVPToken(
    vpTokenMap, issuerPublicKeys, null, trustedRoots, state);
```

<br>

### 1.5.20 isSessionExpired

### Class Name
`OID4VPHelperService`

### Function Name
`isSessionExpired`

### Function Introduction
`Checks whether the session TTL has passed since createdAt. When it has, changes the status to EXPIRED, sets expiresAt and saves the session.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| session | VerificationSession | Verification session | M | createdAt must not be null |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true if expired | M | Same behavior as AuthorizationService.isSessionExpired |

### Function Declaration

```java
boolean isSessionExpired(VerificationSession session)
```

### Function Usage
```java
boolean expired = oid4VPHelperService.isSessionExpired(session);
```

<br>

### 1.5.21 processVPTokenWithDCQL

### Class Name
`OID4VPHelperService`

### Function Name
`processVPTokenWithDCQL`

### Function Introduction
`Verifies every credential of the VP Token against the session DCQL query, then stores the encrypted VP Token and completes the session. Does not check the session status or TTL; handleVPToken does.`

1. For each credential query ID in the map: the ID must exist in the DCQL query (ERR_CODE_VP_DCQL_ID_MISMATCH, ERR_CODE_VP_DCQL_NO_CREDENTIALS), and more than one credential requires `multiple=true` (ERR_CODE_VP_CREDENTIAL_COUNT_MISMATCH).
2. For each credential: a VPTokenVerifier must support it (ERR_CODE_VP_NO_VERIFIER_FOUND); the format derived by the CredentialAdapter must equal the DCQL format (ERR_CODE_VP_FORMAT_MISMATCH); `meta` must match (ERR_CODE_VP_META_MISMATCH); claim constraints are checked only when `verification.enforceClaimConstraints` is true (ERR_CODE_VP_CLAIM_MISMATCH).
3. kid-based credentials take the next issuer and holder key (ERR_CODE_VP_INSUFFICIENT_KEYS if the list is short). x5c-based credentials (SD_JWT_X5C, MSO_MDOC_X5C) take no key and need trustedRoots unless `verification.skipX5cChainValidation` is true.
4. Presentation binding (client_id, nonce; skipped for dc_api; mdoc also binds the response URL and, for direct_post.jwt, the JWK thumbprint of the first EC key in client_metadata.jwks) and the signature are verified (ERR_CODE_VP_VERIFICATION_FAILED).
5. Every credential query of the DCQL query must be present (ERR_CODE_VP_CREDENTIAL_COUNT_MISMATCH), credential_sets must be satisfied (ERR_CODE_VP_CREDENTIAL_SET_NOT_SATISFIED) and trusted_authorities must match (ERR_CODE_VP_TRUSTED_AUTHORITY_MISMATCH).
6. On success the VP Token JSON is encrypted with VPTokenEncryptor into `session.vpToken`, the status becomes COMPLETED and the session is saved. On failure the status becomes FAILED and 400 `vp_processing_error` (500 for unexpected runtime errors) is returned with the error message.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token map (credential query ID → credentials) | M | Result of parseVPToken |
| issuerPublicKeys | List\<String\> | Base64 encoded compressed issuer public keys | O | Consumed in order by kid-based credentials only |
| holderPublicKeys | List\<String\> | Base64 encoded compressed holder public keys | O | Same index as issuerPublicKeys; can be null |
| trustedRoots | List\<X509Certificate\> | Trusted root certificates for x5c-based credentials | O | 5-argument overload only |
| session | VerificationSession | Verification session | M | [Link](#32-verificationsession) |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| ServiceResult\<Map\<String, Object\>\> | Verification result | M | Success: {redirect_uri} if client_metadata has callback_url, otherwise an empty map |

### Function Declaration

```java
ServiceResult<Map<String, Object>> processVPTokenWithDCQL(
    Map<String, List<Object>> vpTokenMap,
    List<String> issuerPublicKeys,
    List<String> holderPublicKeys,
    VerificationSession session)

ServiceResult<Map<String, Object>> processVPTokenWithDCQL(
    Map<String, List<Object>> vpTokenMap,
    List<String> issuerPublicKeys,
    List<String> holderPublicKeys,
    List<X509Certificate> trustedRoots,
    VerificationSession session)
```

### Function Usage
```java
VerificationSession session = sessionRepository.findByState(state).orElseThrow();
ServiceResult<Map<String, Object>> result = oid4VPHelperService.processVPTokenWithDCQL(
    vpTokenMap, issuerPublicKeys, holderPublicKeys, trustedRoots, session);
```

<br>

### 1.5.22 parseDcqlQuery

### Class Name
`OID4VPHelperService`

### Function Name
`parseDcqlQuery`

### Function Introduction
`Parses a DCQL query JSON string into a DCQLQuery object.`

Throws OID4VPException with ERR_CODE_DCQL_PARSE_FAILED if the JSON is invalid.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| dcqlQueryJson | String | DCQL query JSON | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| DCQLQuery | Parsed DCQL query | O | null if the input is null or blank |

### Function Declaration

```java
DCQLQuery parseDcqlQuery(String dcqlQueryJson) throws OID4VPException
```

### Function Usage
```java
DCQLQuery dcqlQuery = oid4VPHelperService.parseDcqlQuery(session.getDcqlQuery());
```

<br>

### 1.5.23 validateDcqlCredentialId

### Class Name
`OID4VPHelperService`

### Function Name
`validateDcqlCredentialId`

### Function Introduction
`Checks that a vp_token key (credential query ID) is defined in the DCQL query.`

Throws OID4VPException with ERR_CODE_VP_DCQL_NO_CREDENTIALS if the query has no credentials and ERR_CODE_VP_DCQL_ID_MISMATCH if the ID is not defined.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| dcqlQuery | DCQLQuery | DCQL query | O | No check if null |
| credentialType | String | Credential query ID from vp_token | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void validateDcqlCredentialId(DCQLQuery dcqlQuery, String credentialType) throws OID4VPException
```

### Function Usage
```java
oid4VPHelperService.validateDcqlCredentialId(dcqlQuery, "my_credential");
```

<br>

## 1.6 ScopeToDCQLMapperService

Spring bean that maps OAuth scope values to DCQL queries. Enabled mappings are read from `DCQLScopeMappingRepository` into an in-memory cache; `scopeToDCQL` reads only the cache. The CRUD methods (1.6.11 to 1.6.17) are meant for an administration API.

### 1.6.1 init

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`init`

### Function Introduction
`Loads the enabled scope mappings into the cache. Called once by Spring (@PostConstruct) when the bean is created.`

Mappings whose JSON cannot be parsed or whose credential or claim IDs are duplicated are skipped with an error log. If the repository throws a RuntimeException, a RuntimeException wrapping OID4VPException (ERR_CODE_SCOPE_LOAD_FAILED) is thrown and bean creation fails.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void init()
```

### Function Usage
```java
// Called by Spring. To reload later, use reloadMappings().
```

<br>

### 1.6.2 getScopeMappings

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`getScopeMappings`

### Function Introduction
`Returns the cached scope → DCQL query mappings. Reloads from the repository if the cache is empty.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, DCQLQuery\> | Enabled mappings (scope → query) | M | The cache instance itself; do not modify |

### Function Declaration

```java
Map<String, DCQLQuery> getScopeMappings()
```

### Function Usage
```java
Set<String> scopes = scopeToDCQLMapperService.getScopeMappings().keySet();
```

<br>

### 1.6.3 reloadMappings

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`reloadMappings`

### Function Introduction
`Reloads the enabled mappings from the repository into the cache.`

Throws the same RuntimeException as init on repository errors.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void reloadMappings()
```

### Function Usage
```java
scopeToDCQLMapperService.reloadMappings(); // after changing the repository directly
```

<br>

### 1.6.4 clearCache

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`clearCache`

### Function Introduction
`Empties the cache. scopeToDCQL does not reload by itself, so scope lookups fail until reloadMappings or getScopeMappings is called.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void clearCache()
```

### Function Usage
```java
scopeToDCQLMapperService.clearCache();
scopeToDCQLMapperService.reloadMappings();
```

<br>

### 1.6.5 scopeToDCQL

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`scopeToDCQL`

### Function Introduction
`Converts a space-separated scope string into a DCQL query using the cache. Unknown scope values are ignored; several matches are merged with mergeDCQLQueries.`

Throws OID4VPException (ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID, ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID) when merged queries share IDs.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| scope | String | Scope string, e.g. "pid mdl" | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| DCQLQuery | DCQL query | O | null if scope is blank or no value is mapped |

### Function Declaration

```java
DCQLQuery scopeToDCQL(String scope) throws OID4VPException
```

### Function Usage
```java
DCQLQuery dcqlQuery = scopeToDCQLMapperService.scopeToDCQL("pid mdl");
```

<br>

### 1.6.6 saveScopeMapping

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`saveScopeMapping`

### Function Introduction
`Inserts or updates the mapping of a scope (looked up by scope) and puts the query into the cache.`

A new mapping is saved with enabled=true; an existing mapping keeps its enabled flag, but the query is put into the cache even if the mapping is disabled. Throws OID4VPException with ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID or ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID, and ERR_CODE_SCOPE_SAVE_FAILED if serialization fails.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| scope | String | Scope value | M |  |
| dcqlQuery | DCQLQuery | DCQL query | M | Credential and claim IDs must be unique |
| description | String | Description | O | 3-argument overload only. The 2-argument overload sets null, overwriting an existing description |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void saveScopeMapping(String scope, DCQLQuery dcqlQuery, String description) throws OID4VPException

void saveScopeMapping(String scope, DCQLQuery dcqlQuery) throws OID4VPException
```

### Function Usage
```java
scopeToDCQLMapperService.saveScopeMapping("pid", dcqlQuery, "Person identification data");
```

<br>

### 1.6.7 deleteScopeMapping

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`deleteScopeMapping`

### Function Introduction
`Deletes the mapping of a scope from the repository and the cache.`

Repository errors are thrown as a RuntimeException wrapping OID4VPException (ERR_CODE_SCOPE_DELETE_FAILED).

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| scope | String | Scope value | M | No error if it does not exist |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void deleteScopeMapping(String scope)
```

### Function Usage
```java
scopeToDCQLMapperService.deleteScopeMapping("pid");
```

<br>

### 1.6.8 setEnabled

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`setEnabled`

### Function Introduction
`Enables or disables the mapping of a scope and updates the cache.`

Throws a RuntimeException wrapping OID4VPException: ERR_CODE_SCOPE_NOT_FOUND if the scope does not exist, ERR_CODE_SCOPE_UPDATE_FAILED if the stored query cannot be parsed.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| scope | String | Scope value | M | Must exist |
| enabled | boolean | true to enable | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void setEnabled(String scope, boolean enabled)
```

### Function Usage
```java
scopeToDCQLMapperService.setEnabled("pid", false);
```

<br>

### 1.6.9 mergeDCQLQueries

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`mergeDCQLQueries`

### Function Introduction
`Merges several DCQL queries into one: credentials and credential_sets are concatenated in order; transaction_data is dropped.`

Throws OID4VPException with ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID or ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID if an ID appears in more than one query.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| queries | List\<DCQLQuery\> | Queries to merge | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| DCQLQuery | Merged query | M |  |

### Function Declaration

```java
DCQLQuery mergeDCQLQueries(List<DCQLQuery> queries) throws OID4VPException
```

### Function Usage
```java
DCQLQuery merged = scopeToDCQLMapperService.mergeDCQLQueries(List.of(pidQuery, mdlQuery));
```

<br>

### 1.6.10 validateUniqueIdentifiers

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`validateUniqueIdentifiers`

### Function Introduction
`Checks that credential IDs are unique and that claim IDs are unique across the whole query (not only within a credential). claim_sets entries that reference unknown claim IDs are only logged.`

Throws OID4VPException with ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID or ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| query | DCQLQuery | DCQL query | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void validateUniqueIdentifiers(DCQLQuery query) throws OID4VPException
```

### Function Usage
```java
scopeToDCQLMapperService.validateUniqueIdentifiers(dcqlQuery);
```

<br>

### 1.6.11 getAllScopeMappings

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`getAllScopeMappings`

### Function Introduction
`Returns all mappings in the repository, including disabled ones, as maps.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| List\<Map\<String, Object\>\> | Mappings | M | dcqlQuery is a parsed object, or the raw string plus dcqlQueryParseError; createdAt and updatedAt are ISO strings |

### Function Declaration

```java
List<Map<String, Object>> getAllScopeMappings()
```

### Function Usage
```java
List<Map<String, Object>> mappings = scopeToDCQLMapperService.getAllScopeMappings();
```

<br>

### 1.6.12 getScopeMappingById

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`getScopeMappingById`

### Function Introduction
`Returns one mapping by ID as a map.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| id | Long | Mapping ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Mapping as a map: id, scope, dcqlQuery, description, enabled, createdAt, updatedAt | O | null if not found |

### Function Declaration

```java
Map<String, Object> getScopeMappingById(Long id)
```

### Function Usage
```java
Map<String, Object> mapping = scopeToDCQLMapperService.getScopeMappingById(1L);
```

<br>

### 1.6.13 createScopeMapping

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`createScopeMapping`

### Function Introduction
`Creates a new enabled mapping and reloads the cache.`

Throws OID4VPException with ERR_CODE_SCOPE_ALREADY_EXISTS, ERR_CODE_DCQL_PARSE_FAILED, ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID or ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID. The query is not checked with DCQLQueryValidator.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| scope | String | Scope value | M | Must not exist yet |
| dcqlJson | String | DCQL query JSON | M | Stored as given |
| description | String | Description | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Created mapping | M | Same keys as 1.6.11 |

### Function Declaration

```java
Map<String, Object> createScopeMapping(String scope, String dcqlJson, String description) throws OID4VPException
```

### Function Usage
```java
Map<String, Object> created = scopeToDCQLMapperService.createScopeMapping("pid", dcqlJson, "PID");
```

<br>

### 1.6.14 updateScopeMappingById

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`updateScopeMappingById`

### Function Introduction
`Updates the given fields of a mapping and reloads the cache. null or blank values leave a field unchanged (description: only null).`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| id | Long | Mapping ID | M |  |
| scope | String | New scope value | O | ERR_CODE_SCOPE_ALREADY_EXISTS if used by another mapping |
| dcqlJson | String | New DCQL query JSON | O | Parsed and ID-checked |
| description | String | New description | O |  |
| enabled | Boolean | New enabled flag | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Updated mapping | O | null if the ID does not exist |

### Function Declaration

```java
Map<String, Object> updateScopeMappingById(Long id, String scope, String dcqlJson, String description, Boolean enabled) throws OID4VPException
```

### Function Usage
```java
Map<String, Object> updated = scopeToDCQLMapperService.updateScopeMappingById(1L, null, null, "PID v2", null);
```

<br>

### 1.6.15 deleteScopeMappingById

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`deleteScopeMappingById`

### Function Introduction
`Deletes a mapping by ID and reloads the cache.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| id | Long | Mapping ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true if deleted, false if the ID does not exist | M |  |

### Function Declaration

```java
boolean deleteScopeMappingById(Long id)
```

### Function Usage
```java
boolean deleted = scopeToDCQLMapperService.deleteScopeMappingById(1L);
```

<br>

### 1.6.16 toggleEnabledById

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`toggleEnabledById`

### Function Introduction
`Flips the enabled flag of a mapping and reloads the cache.`

Runtime errors (including a null enabled value) are thrown as OID4VPException with ERR_CODE_SCOPE_UPDATE_FAILED.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| id | Long | Mapping ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Updated mapping | O | null if the ID does not exist |

### Function Declaration

```java
Map<String, Object> toggleEnabledById(Long id) throws OID4VPException
```

### Function Usage
```java
Map<String, Object> toggled = scopeToDCQLMapperService.toggleEnabledById(1L);
```

<br>

### 1.6.17 validateDcqlQueryJson

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`validateDcqlQueryJson`

### Function Introduction
`Parses a DCQL query JSON and checks ID uniqueness without saving. Errors are returned in the map, not thrown.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| dcqlJson | String | DCQL query JSON | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | {valid: true, parsedQuery, warnings?} or {valid: false, error} | M | warnings has "credentials array is empty" when there are no credentials |

### Function Declaration

```java
Map<String, Object> validateDcqlQueryJson(String dcqlJson)
```

### Function Usage
```java
boolean valid = (Boolean) scopeToDCQLMapperService.validateDcqlQueryJson(dcqlJson).get("valid");
```

<br>

## 1.7 VerifierConfigService

Spring bean that loads the `OID4VPConfig` stored under type `OID4VP` in `OID4VPRepository` and caches it. All other services read the configuration through `getOID4VPConfig`.

### 1.7.1 init

### Class Name
`VerifierConfigService`

### Function Name
`init`

### Function Introduction
`Loads the configuration into the cache. Called once by Spring (@PostConstruct); the application fails to start if the configuration is missing or invalid.`

Throws a RuntimeException wrapping OID4VPException: ERR_CODE_CONFIG_NOT_FOUND if there is no record of type OID4VP, ERR_CODE_CONFIG_LOAD_FAILED if its JSON cannot be parsed.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void init()
```

### Function Usage
```java
// Called by Spring. OID4VPRepository must already hold a record of type "OID4VP".
```

<br>

### 1.7.2 getOID4VPConfig

### Class Name
`VerifierConfigService`

### Function Name
`getOID4VPConfig`

### Function Introduction
`Returns the cached configuration, loading it from the repository if the cache is empty.`

Throws a RuntimeException wrapping OID4VPException: ERR_CODE_CONFIG_NOT_FOUND if there is no record of type OID4VP, ERR_CODE_CONFIG_LOAD_FAILED if its JSON cannot be parsed.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| OID4VPConfig | Verifier configuration | M | [Link](#36-oid4vpconfig). Shared cached instance |

### Function Declaration

```java
OID4VPConfig getOID4VPConfig()
```

### Function Usage
```java
String clientId = verifierConfigService.getOID4VPConfig().buildClientId();
```

<br>

### 1.7.3 reloadConfig

### Class Name
`VerifierConfigService`

### Function Name
`reloadConfig`

### Function Introduction
`Reloads the configuration from the repository into the cache and returns it.`

Throws a RuntimeException wrapping OID4VPException: ERR_CODE_CONFIG_NOT_FOUND if there is no record of type OID4VP, ERR_CODE_CONFIG_LOAD_FAILED if its JSON cannot be parsed.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| OID4VPConfig | Reloaded configuration | M |  |

### Function Declaration

```java
OID4VPConfig reloadConfig()
```

### Function Usage
```java
OID4VPConfig config = verifierConfigService.reloadConfig();
```

<br>

### 1.7.4 clearCache

### Class Name
`VerifierConfigService`

### Function Name
`clearCache`

### Function Introduction
`Clears the cache so that the next getOID4VPConfig call reloads the configuration.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void clearCache()
```

### Function Usage
```java
verifierConfigService.clearCache();
```

<br>

### 1.7.5 saveOID4VPConfig

### Class Name
`VerifierConfigService`

### Function Name
`saveOID4VPConfig`

### Function Introduction
`Serializes the configuration to JSON, inserts or updates the record of type OID4VP and replaces the cache.`

Serialization failures are thrown as a RuntimeException wrapping OID4VPException (ERR_CODE_CONFIG_SAVE_FAILED). VPTokenEncryptor reads crypto.vpTokenEncryptionKey only when it is created, so a new key takes effect after a restart.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| config | OID4VPConfig | Configuration to save | M | [Link](#36-oid4vpconfig) |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void saveOID4VPConfig(OID4VPConfig config)
```

### Function Usage
```java
OID4VPConfig config = verifierConfigService.getOID4VPConfig();
config.getSession().setSessionTtl(600000);
verifierConfigService.saveOID4VPConfig(config);
```

<br>

## 1.8 ConfigService

Spring bean for administering the raw configuration records (`OID4VPConfigDto`) of `OID4VPRepository`. Creating or updating a record of type `OID4VP` reloads the `VerifierConfigService` cache.

### 1.8.1 getAllConfigs

### Class Name
`ConfigService`

### Function Name
`getAllConfigs`

### Function Introduction
`Returns all configuration records as maps.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| List\<Map\<String, Object\>\> | Records | M | config is a parsed object, or the raw string plus configParseError |

### Function Declaration

```java
List<Map<String, Object>> getAllConfigs()
```

### Function Usage
```java
List<Map<String, Object>> configs = configService.getAllConfigs();
```

<br>

### 1.8.2 getConfigById

### Class Name
`ConfigService`

### Function Name
`getConfigById`

### Function Introduction
`Returns one configuration record by ID as a map.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| id | Long | Record ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Record as a map: id, type, config, createdAt, updatedAt | O | null if not found |

### Function Declaration

```java
Map<String, Object> getConfigById(Long id)
```

### Function Usage
```java
Map<String, Object> config = configService.getConfigById(1L);
```

<br>

### 1.8.3 createConfig

### Class Name
`ConfigService`

### Function Name
`createConfig`

### Function Introduction
`Creates a configuration record after checking that the type is unused and the JSON parses as OID4VPConfig.`

Throws OID4VPException with ERR_CODE_CONFIG_ALREADY_EXISTS or ERR_CODE_CONFIG_LOAD_FAILED (invalid JSON).

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| type | String | Record type | M | The SDK reads only "OID4VP" |
| configJson | String | OID4VPConfig JSON | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Created record | M |  |

### Function Declaration

```java
Map<String, Object> createConfig(String type, String configJson) throws OID4VPException
```

### Function Usage
```java
Map<String, Object> created = configService.createConfig("OID4VP", configJson);
```

<br>

### 1.8.4 updateConfig

### Class Name
`ConfigService`

### Function Name
`updateConfig`

### Function Introduction
`Updates the type and/or JSON of a record. null or blank values leave a field unchanged.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| id | Long | Record ID | M |  |
| type | String | New type | O | ERR_CODE_CONFIG_ALREADY_EXISTS if used by another record |
| configJson | String | New OID4VPConfig JSON | O | ERR_CODE_CONFIG_LOAD_FAILED if invalid |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Updated record | O | null if the ID does not exist |

### Function Declaration

```java
Map<String, Object> updateConfig(Long id, String type, String configJson) throws OID4VPException
```

### Function Usage
```java
Map<String, Object> updated = configService.updateConfig(1L, null, configJson);
```

<br>

### 1.8.5 deleteConfig

### Class Name
`ConfigService`

### Function Name
`deleteConfig`

### Function Introduction
`Deletes a configuration record by ID. The VerifierConfigService cache is not cleared.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| id | Long | Record ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true if deleted, false if the ID does not exist | M |  |

### Function Declaration

```java
boolean deleteConfig(Long id)
```

### Function Usage
```java
boolean deleted = configService.deleteConfig(2L);
```

<br>

### 1.8.6 validateConfig

### Class Name
`ConfigService`

### Function Name
`validateConfig`

### Function Introduction
`Parses a configuration JSON without saving and reports missing basic fields as warnings. Errors are returned in the map, not thrown.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| configJson | String | OID4VPConfig JSON | M | Must not be null |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | {valid: true, parsedConfig, warnings?} or {valid: false, error} | M | Warnings for empty baseUrl, clientName, clientId.scheme, clientId.value |

### Function Declaration

```java
Map<String, Object> validateConfig(String configJson)
```

### Function Usage
```java
Map<String, Object> check = configService.validateConfig(configJson);
```

<br>

### 1.8.7 validateConfigJson

### Class Name
`ConfigService`

### Function Name
`validateConfigJson`

### Function Introduction
`Checks that a JSON string parses as OID4VPConfig.`

Throws OID4VPException with ERR_CODE_CONFIG_LOAD_FAILED if parsing fails.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| configJson | String | OID4VPConfig JSON | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void validateConfigJson(String configJson) throws OID4VPException
```

### Function Usage
```java
configService.validateConfigJson(configJson);
```

<br>

## 1.9 ClientMetadataService

### 1.9.1 createClientMetadata

### Class Name
`ClientMetadataService`

### Function Name
`createClientMetadata`

### Function Introduction
`Creates the default client metadata from the configuration (client_name and vp_formats_supported).`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| ClientMetadata | Default client metadata | M | [Link](#310-clientmetadata) |

### Function Declaration

```java
ClientMetadata createClientMetadata()
```

### Function Usage
```java
ClientMetadata metadata = clientMetadataService.createClientMetadata();
```

<br>

### 1.9.2 getVpFormatsSupported

### Class Name
`ClientMetadataService`

### Function Name
`getVpFormatsSupported`

### Function Introduction
`Returns clientMetadata.vpFormatsSupported of the configuration.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | Supported VP formats | M | Empty map by default |

### Function Declaration

```java
Map<String, Object> getVpFormatsSupported()
```

### Function Usage
```java
Map<String, Object> formats = clientMetadataService.getVpFormatsSupported();
```

<br>

## 1.10 SPHelperService

Spring bean with which the relying party application reads the result of a session by transaction ID. The returned VP Token contains the raw credentials, including personal data.

### 1.10.1 getDecryptedVPToken

### Class Name
`SPHelperService`

### Function Name
`getDecryptedVPToken`

### Function Introduction
`Decrypts and returns the VP Token stored in a COMPLETED session.`

Throws OID4VPException with ERR_CODE_GENERAL_NULL_PARAMETER (blank ID), ERR_CODE_AUTH_INVALID_SESSION (not found), ERR_CODE_AUTH_SESSION_NOT_COMPLETED (status is not COMPLETED), ERR_CODE_VP_TOKEN_NULL (no stored VP Token), ERR_CODE_CRYPTO_DECRYPT_FAILED or ERR_CODE_VP_TOKEN_PARSE_FAILED.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| transactionId | String | Transaction identifier returned by initiateVerification | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | {transactionId, status, vpToken, nonce, createdAt, updatedAt} | M | vpToken is a map of credential query ID → credentials |

### Function Declaration

```java
Map<String, Object> getDecryptedVPToken(String transactionId) throws OID4VPException
```

### Function Usage
```java
Map<String, Object> result = spHelperService.getDecryptedVPToken(transactionId);
```

<br>

### 1.10.2 getDecryptedVPTokenWithParsedClaims

### Class Name
`SPHelperService`

### Function Name
`getDecryptedVPTokenWithParsedClaims`

### Function Introduction
`Decrypts the stored VP Token and parses each credential with the CredentialAdapter of the format requested in the session DCQL query.`

Throws OID4VPException with ERR_CODE_GENERAL_NULL_PARAMETER (blank ID), ERR_CODE_AUTH_INVALID_SESSION (not found), ERR_CODE_AUTH_SESSION_NOT_COMPLETED (status is not COMPLETED), ERR_CODE_VP_TOKEN_NULL (no stored VP Token), ERR_CODE_CRYPTO_DECRYPT_FAILED or ERR_CODE_VP_TOKEN_PARSE_FAILED.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| transactionId | String | Transaction identifier returned by initiateVerification | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | {transactionId, status, credentials, nonce, createdAt} | M | Each credential: {id, format, claims, metadata}, or {id, format, parseError} if parsing failed |

### Function Declaration

```java
Map<String, Object> getDecryptedVPTokenWithParsedClaims(String transactionId) throws OID4VPException
```

### Function Usage
```java
Map<String, Object> result = spHelperService.getDecryptedVPTokenWithParsedClaims(transactionId);
List<Map<String, Object>> credentials = (List<Map<String, Object>>) result.get("credentials");
```

<br>

### 1.10.3 getSessionStatus

### Class Name
`SPHelperService`

### Function Name
`getSessionStatus`

### Function Introduction
`Returns the status of a session. Does not evaluate the TTL, so an expired session keeps its previous status until a TTL check runs.`

Throws OID4VPException with ERR_CODE_GENERAL_NULL_PARAMETER (blank ID) or ERR_CODE_AUTH_INVALID_SESSION (not found).

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| transactionId | String | Transaction identifier returned by initiateVerification | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Map\<String, Object\> | {transactionId, status, hasVpToken, createdAt, expiresAt, updatedAt} | M |  |

### Function Declaration

```java
Map<String, Object> getSessionStatus(String transactionId) throws OID4VPException
```

### Function Usage
```java
String status = (String) spHelperService.getSessionStatus(transactionId).get("status");
```

<br>

## 1.11 DCQLQueryValidator

### 1.11.1 validate

### Class Name
`DCQLQueryValidator`

### Function Name
`validate`

### Function Introduction
`Validates the structure of a DCQL query and collects errors and warnings. Does not throw.`

- Errors: credentials missing or empty; credential id or format missing; id with characters other than letters, digits, "_" and "-"; duplicate credential ID; duplicate claim ID within a credential; missing path (namespace + claim_name or path for mso_mdoc and mso_mdoc-did); path elements other than non-empty strings, integers and null; invalid claim_sets or credential_sets references; trusted_authorities without type or values; meta.vct_values not an array; meta.doctype_value not a string.
- Warnings: format not supported by a registered adapter and not one of jwt_vc_json, jwt_vc, ldp_vc, mso_mdoc, mso_mdoc-did; empty values; mixed value types; empty trusted_authorities; unknown trusted authority type; empty meta.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| dcqlQuery | DCQLQuery | DCQL query | O | null produces an error |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| DCQLQueryValidator.ValidationResult | Validation result | M | See the table below |

### Function Declaration

```java
static DCQLQueryValidator.ValidationResult validate(DCQLQuery dcqlQuery)
```

### Function Usage
```java
DCQLQueryValidator.ValidationResult result = DCQLQueryValidator.validate(dcqlQuery);
if (!result.isValid()) {
    String reason = String.join(", ", result.getErrors());
}
```

<br>

### ValidationResult

`DCQLQueryValidator.ValidationResult` is a public static nested class.

| Method | Return Type | Description |
|--------|-------------|-------------|
| `addError(String error)` | void | Adds an error |
| `addWarning(String warning)` | void | Adds a warning |
| `getErrors()` | List\<String\> | Unmodifiable list of errors |
| `getWarnings()` | List\<String\> | Unmodifiable list of warnings |
| `isValid()` | boolean | true if there is no error |
| `hasErrors()` | boolean | true if there is an error |
| `hasWarnings()` | boolean | true if there is a warning |
| `getSummary()` | String | "Validation: N errors, M warnings" |

<br>

## 1.12 CredentialAdapterRegistry

Singleton registry of `CredentialAdapter` instances used by `DCQLCredentialMatcher` and `DCQLQueryValidator`. It is created with `SDJWTCredentialAdapter`, `OpenDIDVCCredentialAdapter` and `MDocCredentialAdapter`, in that order.

### 1.12.1 getInstance

### Class Name
`CredentialAdapterRegistry`

### Function Name
`getInstance`

### Function Introduction
`Returns the singleton registry.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| CredentialAdapterRegistry | Registry | M |  |

### Function Declaration

```java
static CredentialAdapterRegistry getInstance()
```

### Function Usage
```java
CredentialAdapterRegistry registry = CredentialAdapterRegistry.getInstance();
```

<br>

### 1.12.2 registerAdapter

### Class Name
`CredentialAdapterRegistry`

### Function Name
`registerAdapter`

### Function Introduction
`Appends an adapter. Lookups return the first adapter that supports a format, so an added adapter cannot replace a default adapter for the same format.`

The adapter list is not synchronized; register adapters during startup, before requests are processed.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| adapter | CredentialAdapter | Adapter to register | O | [Link](#23-credentialadapter). null is ignored |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void registerAdapter(CredentialAdapter adapter)
```

### Function Usage
```java
CredentialAdapterRegistry registry = CredentialAdapterRegistry.getInstance();
registry.registerAdapter(new MyCredentialAdapter()); // register once at startup
```

<br>

### 1.12.3 findAdapter

### Class Name
`CredentialAdapterRegistry`

### Function Name
`findAdapter`

### Function Introduction
`Returns the first adapter whose supports(format) is true.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| format | String | Credential format | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Optional\<CredentialAdapter\> | Matching adapter | M | Empty if none |

### Function Declaration

```java
Optional<CredentialAdapter> findAdapter(String format)
```

### Function Usage
```java
CredentialAdapterRegistry registry = CredentialAdapterRegistry.getInstance();
Optional<CredentialAdapter> adapter = registry.findAdapter("mso_mdoc");
```

<br>

### 1.12.4 detectAdapter

### Class Name
`CredentialAdapterRegistry`

### Function Name
`detectAdapter`

### Function Introduction
`Guesses the adapter from the raw credential content when the format is unknown.`

Rules, in order: contains "~" → dc+sd-jwt adapter; contains "@context" and "VerifiablePresentation" → opendid_vc adapter; Base64 or Base64URL CBOR DeviceResponse → mso_mdoc adapter.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| rawCredential | String | Raw credential | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Optional\<CredentialAdapter\> | Detected adapter | M | Empty if null, blank or not recognized |

### Function Declaration

```java
Optional<CredentialAdapter> detectAdapter(String rawCredential)
```

### Function Usage
```java
CredentialAdapterRegistry registry = CredentialAdapterRegistry.getInstance();
Optional<CredentialAdapter> adapter = registry.detectAdapter(rawCredential);
```

<br>

### 1.12.5 getAllSupportedFormats

### Class Name
`CredentialAdapterRegistry`

### Function Name
`getAllSupportedFormats`

### Function Introduction
`Returns the formats supported by all registered adapters.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| Set\<String\> | Unmodifiable set of formats | M | Default: vc+sd-jwt, dc+sd-jwt, dc+sd-jwt-did, opendid_vc, mso_mdoc, mso_mdoc-did |

### Function Declaration

```java
Set<String> getAllSupportedFormats()
```

### Function Usage
```java
CredentialAdapterRegistry registry = CredentialAdapterRegistry.getInstance();
Set<String> formats = registry.getAllSupportedFormats();
```

<br>

### 1.12.6 isFormatSupported

### Class Name
`CredentialAdapterRegistry`

### Function Name
`isFormatSupported`

### Function Introduction
`Returns whether any registered adapter supports the format.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| format | String | Credential format | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| boolean | true if supported | M |  |

### Function Declaration

```java
boolean isFormatSupported(String format)
```

### Function Usage
```java
CredentialAdapterRegistry registry = CredentialAdapterRegistry.getInstance();
boolean ok = registry.isFormatSupported("dc+sd-jwt-did");
```

<br>

### 1.12.7 getAllAdapters

### Class Name
`CredentialAdapterRegistry`

### Function Name
`getAllAdapters`

### Function Introduction
`Returns the registered adapters in lookup order.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| List\<CredentialAdapter\> | Unmodifiable list | M |  |

### Function Declaration

```java
List<CredentialAdapter> getAllAdapters()
```

### Function Usage
```java
CredentialAdapterRegistry registry = CredentialAdapterRegistry.getInstance();
List<CredentialAdapter> adapters = registry.getAllAdapters();
```

<br>

## 1.13 VPTokenEncryptor

Spring bean (`@Component`) that encrypts the verified VP Token before it is stored in the session, using AES-256-GCM with `crypto.vpTokenEncryptionKey`.

### 1.13.1 VPTokenEncryptor

### Class Name
`VPTokenEncryptor`

### Function Name
`VPTokenEncryptor`

### Function Introduction
`Creates the encryptor with the key read once from crypto.vpTokenEncryptionKey (Base64, 32 bytes).`

Throws a RuntimeException wrapping OID4VPException with ERR_CODE_CRYPTO_KEY_NOT_CONFIGURED (no key) or ERR_CODE_CRYPTO_INVALID_KEY_LENGTH (not 32 bytes), and IllegalArgumentException if the key is not Base64. As a bean, this stops the application from starting.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| configService | VerifierConfigService | Configuration service | M | [Link](#17-verifierconfigservice) |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| VPTokenEncryptor | Created instance | M |  |

### Function Declaration

```java
VPTokenEncryptor(VerifierConfigService configService)
```

### Function Usage
```java
VPTokenEncryptor encryptor = new VPTokenEncryptor(verifierConfigService); // usually injected by Spring
```

<br>

### 1.13.2 encrypt

### Class Name
`VPTokenEncryptor`

### Function Name
`encrypt`

### Function Introduction
`Encrypts text with AES-256-GCM using a random 12-byte IV.`

Failures are thrown as a RuntimeException wrapping OID4VPException (ERR_CODE_CRYPTO_ENCRYPT_FAILED).

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| plainText | String | Text to encrypt | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | Base64(IV + ciphertext + tag) | O | null if the input is null or empty |

### Function Declaration

```java
String encrypt(String plainText)
```

### Function Usage
```java
String encrypted = vpTokenEncryptor.encrypt(vpTokenJson);
```

<br>

### 1.13.3 decrypt

### Class Name
`VPTokenEncryptor`

### Function Name
`decrypt`

### Function Introduction
`Decrypts a value produced by encrypt.`

Invalid Base64, a wrong key or a tampered value is thrown as a RuntimeException wrapping OID4VPException (ERR_CODE_CRYPTO_DECRYPT_FAILED).

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| encryptedBase64 | String | Base64(IV + ciphertext + tag) | O |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | Plain text | O | null if the input is null or empty |

### Function Declaration

```java
String decrypt(String encryptedBase64)
```

### Function Usage
```java
String vpTokenJson = vpTokenEncryptor.decrypt(session.getVpToken());
```

<br>

### 1.13.4 generateKey

### Class Name
`VPTokenEncryptor`

### Function Name
`generateKey`

### Function Introduction
`Generates a random 32-byte key encoded in Base64, for use as crypto.vpTokenEncryptionKey.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | Base64-encoded 32-byte key | M |  |

### Function Declaration

```java
static String generateKey()
```

### Function Usage
```java
String key = VPTokenEncryptor.generateKey();
```

<br>

## 1.14 JweResponseDecryptor

Spring bean (`@Component`) that decrypts Authorization Responses sent as JWE (`direct_post.jwt`). Only `alg=ECDH-ES` with `enc=A256GCM` is accepted, regardless of the `encryption` configuration. The recipient private key is managed by the application.

### 1.14.1 parseHeader

### Class Name
`JweResponseDecryptor`

### Function Name
`parseHeader`

### Function Introduction
`Reads the JWE protected header without decrypting, for example to pick the private key by kid.`

Throws OID4VPException with ERR_CODE_CRYPTO_JWE_HEADER_PARSE_FAILED if the input is null or not a JWE.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| jweCompact | String | Compact JWE (the response parameter) | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| JWEHeader | Protected header (Nimbus JOSE) | M |  |

### Function Declaration

```java
JWEHeader parseHeader(String jweCompact) throws OID4VPException
```

### Function Usage
```java
String kid = jweResponseDecryptor.parseHeader(responseJwe).getKeyID();
```

<br>

### 1.14.2 decrypt

### Class Name
`JweResponseDecryptor`

### Function Name
`decrypt`

### Function Introduction
`Decrypts a compact JWE with the recipient EC private key.`

Throws OID4VPException with ERR_CODE_CRYPTO_JWE_DECRYPT_FAILED for null arguments, another alg/enc, a parse error or a decryption failure.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| jweCompact | String | Compact JWE | M |  |
| recipientPrivateKey | ECPrivateKey | Private key matching the public key advertised in client_metadata.jwks | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| JweResponseDecryptor.DecryptedResponse | Plaintext and protected header | M | See the table below |

### Function Declaration

```java
JweResponseDecryptor.DecryptedResponse decrypt(String jweCompact, ECPrivateKey recipientPrivateKey) throws OID4VPException
```

### Function Usage
```java
ECPrivateKey responseKey = ...; // selected by parseHeader(responseJwe).getKeyID()
JweResponseDecryptor.DecryptedResponse decrypted = jweResponseDecryptor.decrypt(responseJwe, responseKey);
String payload = decrypted.getPlaintext(); // JSON with vp_token and state
```

<br>

### DecryptedResponse

`JweResponseDecryptor.DecryptedResponse` is a public static nested class created by `DecryptedResponse(String plaintext, JWEHeader protectedHeader)`.

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getPlaintext()` | String | Decrypted payload (for direct_post.jwt, the JSON object of the response parameters) |
| `getProtectedHeader()` | JWEHeader | Protected header of the JWE |

<br>

## 1.15 SignedJWT

Minimal JWS builder used by `AuthorizationService`. The header and payload maps are serialized with Jackson and signed by a `JWSSigner`.

### 1.15.1 SignedJWT

### Class Name
`SignedJWT`

### Function Name
`SignedJWT`

### Function Introduction
`Creates an unsigned JWT from header and payload maps. The maps are kept by reference and not validated.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| header | Map\<String, Object\> | JWS header | M | alg must match the signer |
| payload | Map\<String, Object\> | JWT claims | M |  |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| SignedJWT | Created instance | M |  |

### Function Declaration

```java
SignedJWT(Map<String, Object> header, Map<String, Object> payload)
```

### Function Usage
```java
SignedJWT jwt = new SignedJWT(Map.of("alg", "ES256", "typ", "oauth-authz-req+jwt"), payload);
```

<br>

### 1.15.2 sign

### Class Name
`SignedJWT`

### Function Name
`sign`

### Function Introduction
`Signs base64url(header).base64url(payload) with the signer and keeps the signature.`

Throws OID4VPException with ERR_CODE_JWS_SERIALIZE_FAILED if JSON serialization fails; signer errors are thrown as they are.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| signer | JWSSigner | Signer | M | [Link](#24-jwssigner) |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| void | No return value | - |  |

### Function Declaration

```java
void sign(JWSSigner signer) throws OID4VPException
```

### Function Usage
```java
jwt.sign(new ECDSASigner(privateKey));
```

<br>

### 1.15.3 serialize

### Class Name
`SignedJWT`

### Function Name
`serialize`

### Function Introduction
`Returns the compact JWS. The header and payload are serialized again, so do not change the maps after sign.`

Throws OID4VPException with ERR_CODE_JWS_NOT_SIGNED if sign was not called, and ERR_CODE_JWS_SERIALIZE_FAILED if serialization fails.

### Input Parameters

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| - | - | No parameters | - | |

### Output Parameters

| Type | Description | **M/O** | **Note** |
|------|-------------|---------|----------|
| String | header.payload.signature | M |  |

### Function Declaration

```java
String serialize() throws OID4VPException
```

### Function Usage
```java
String jws = jwt.serialize();
```

<br>

## 1.16 OID4VPRepositoryAutoConfiguration

`OID4VPRepositoryAutoConfiguration` registers in-memory repositories when the application provides none. It is a plain `@Configuration` class: the SDK jar does not list it in `AutoConfiguration.imports`, so it takes effect only when component scanning covers `org.omnione.did.oid4vc.oid4vp.config` (for example `@ComponentScan("org.omnione.did")`) or when it is imported with `@Import`.

### Registered Beans

| Bean Method | Condition | Registered Bean |
|-------------|-----------|-----------------|
| `inMemoryOID4VPRepository()` | `@ConditionalOnMissingBean(OID4VPRepository.class)` | `InMemoryOID4VPRepository` ([Link](#25-oid4vprepository)) |
| `inMemorySessionRepository()` | `@ConditionalOnMissingBean(SessionRepository.class)` | `InMemorySessionRepository` ([Link](#22-sessionrepository)) |
| `inMemoryDCQLScopeMappingRepository()` | `@ConditionalOnMissingBean(DCQLScopeMappingRepository.class)` | `InMemoryDCQLScopeMappingRepository` ([Link](#26-dcqlscopemappingrepository)) |

- Each bean method logs "No ... bean found. Using InMemory... as default." when it registers a default.
- Because this is not a real auto-configuration, `@ConditionalOnMissingBean` only sees beans registered before this class is processed. Register your own repository beans in a package scanned earlier (for example list your package before `org.omnione.did` in `@ComponentScan`) and check the startup log.
- `InMemoryOID4VPRepository` starts empty, and `VerifierConfigService` needs a record of type `OID4VP` at startup. Provide your own `OID4VPRepository` bean that already holds the configuration (see 2.5).

<br>

# 2. Interfaces

## 2.1 CompactSigner

### Declaration

```java
@FunctionalInterface
public interface CompactSigner {
    byte[] sign(String keyId, byte[] hash) throws Exception;
}
```

### Description
`A functional interface that signs a precomputed SHA-256 hash. ECDSASigner uses it when Authorization Requests are signed with a key the SDK cannot access directly (HSM, wallet, etc.).`

- `keyId` is the key ID given to ECDSASigner (AuthorizationService passes the part of verificationMethod after "#"), and `hash` is the SHA-256 digest of the JWS signing input (base64url(header).base64url(payload)). Do not hash it again.
- The return value must have one of the formats in the table below; any other value is rejected with ERR_CODE_JWS_INVALID_FORMAT. An exception thrown by sign becomes ERR_CODE_JWS_SIGN_FAILED. AuthorizationService reports both as ERR_CODE_AUTH_SIGN_FAILED.

### Accepted Return Values

| Return Value | Handling |
|--------------|----------|
| 64 bytes (r and s, IEEE P1363) | Used as is |
| DER-encoded ECDSA signature (first byte 0x30) | Converted to 64-byte P1363 |
| 65 bytes whose first byte is 0x1f or 0x20 (compact signature with a recovery byte) | First byte removed |

### Usage
```java
PrivateKey privateKey = ...; // P-256 private key managed by the application
CompactSigner signer = (keyId, hash) -> {
    Signature sig = Signature.getInstance("NONEwithECDSA"); // hash is already SHA-256
    sig.initSign(privateKey);
    sig.update(hash);
    return sig.sign(); // DER, converted by the SDK
};
```

<br>

## 2.2 SessionRepository

### Declaration

```java
public interface SessionRepository {
    Optional<VerificationSession> findByState(String state);
    Optional<VerificationSession> findByRequestId(String requestId);
    Optional<VerificationSession> findByTransactionId(String transactionId);
    Map<String, VerificationSession> findAll();
    void saveByState(String state, VerificationSession session);
    boolean existsByState(String state);
    void clear();
    int count();
}
```

### Description
`Verification session storage interface. A default InMemory implementation is provided, and custom implementations (Redis, DB, etc.) are possible.`

### Method Contract

| Method | Contract | SDK Caller |
|--------|----------|------------|
| `findByState(String state)` | Return Optional.empty() when not found (also for null); do not throw | OID4VPHelperService.handleVPToken |
| `findByRequestId(String requestId)` | Return Optional.empty() when not found (also for null); do not throw | AuthorizationService.getAuthorizationRequest |
| `findByTransactionId(String transactionId)` | Return Optional.empty() when not found (also for null); do not throw | OID4VPHelperService.resolveStateByTransactionId, SPHelperService |
| `findAll()` | All sessions keyed by state | Not called by the SDK |
| `saveByState(String state, VerificationSession session)` | Insert or update keyed by state. Afterwards the same session must be found by state, requestId and transactionId. All fields must be persisted | InitiationService.initiateVerification (create), AuthorizationService.getAuthorizationRequest (REQUEST_FETCHED), isSessionExpired (EXPIRED), OID4VPHelperService.processVPTokenWithDCQL (COMPLETED, FAILED) |
| `existsByState(String state)` | true if a session exists for state | Not called by the SDK |
| `clear()` | Delete all sessions | Not called by the SDK |
| `count()` | Number of sessions | Not called by the SDK |

- The interface has no delete method and the SDK never removes sessions. Delete expired and finished sessions on the application side (for example a TTL in Redis or a scheduled job).
- `InMemorySessionRepository` implements `SessionRepository` (this section) and is registered by `OID4VPRepositoryAutoConfiguration` when no other bean exists. It keeps sessions in three `ConcurrentHashMap`s (by state, requestId and transactionId) in JVM memory: data is lost on restart, is not shared between instances and is never evicted, and null keys throw NullPointerException. It suits development and single-instance tests.

<br>

## 2.3 CredentialAdapter

### Declaration

```java
public interface CredentialAdapter {
    Set<String> getSupportedFormats();
    boolean supports(String format);
    ParsedCredential parse(String rawCredential) throws DCQLException;
    boolean matchesMetadata(ParsedCredential credential, Map<String, Object> metadata);
    Map<String, Object> extractAllClaims(ParsedCredential credential);
    Set<String> getReservedClaimNames();
    Set<String> extractMatchingClaims(ParsedCredential credential, List<DCQLQuery.ClaimQuery> claimQueries);
    boolean matchesTrustedAuthorities(ParsedCredential credential, List<DCQLQuery.TrustedAuthority> trustedAuthorities);
}
```

### Description
`An adapter interface for processing various Credential formats (SD-JWT, mDoc, OpenDID VC, etc.). Each adapter implements format-specific logic for claim matching and trusted authority validation.`

To support another format, implement this interface and register it with `CredentialAdapterRegistry.getInstance().registerAdapter(...)` (see 1.12).

### Method Contract

| Method | Contract |
|--------|----------|
| `getSupportedFormats()` | Format identifiers handled by the adapter |
| `supports(String format)` | true if format is supported; false for null |
| `parse(String rawCredential)` | Return a ParsedCredential whose format is derived from the content; throw DCQLException for null, blank or unparsable input |
| `matchesMetadata(ParsedCredential credential, Map<String, Object> metadata)` | Check the DCQL meta object; true if metadata is null or empty |
| `extractAllClaims(ParsedCredential credential)` | Return all claims (the default adapters return credential.getAllClaims()). Not called by the SDK |
| `getReservedClaimNames()` | Claim names treated as metadata rather than user claims. Not called by the SDK |
| `extractMatchingClaims(ParsedCredential credential, List<DCQLQuery.ClaimQuery> claimQueries)` | Names of the claims that satisfy the claim queries; all claim names if claimQueries is null or empty. A non-empty result for one query means it is satisfied |
| `matchesTrustedAuthorities(ParsedCredential credential, List<DCQLQuery.TrustedAuthority> trustedAuthorities)` | true if trustedAuthorities is null or empty, or if any authority matches the issuer |

### Implementations

`SDJWTCredentialAdapter`, `OpenDIDVCCredentialAdapter` and `MDocCredentialAdapter` implement `CredentialAdapter` (this section), each with a public no-argument constructor and no additional public methods. They are registered in `CredentialAdapterRegistry` by default.

| Class | Formats | Behavior |
|-------|---------|----------|
| `SDJWTCredentialAdapter` | vc+sd-jwt, dc+sd-jwt, dc+sd-jwt-did | Format from the JWT typ header (else dc+sd-jwt if vct exists, else vc+sd-jwt). Claims: non-reserved payload claims plus disclosures, nested _sd resolved. Metadata: vct, _sd_alg, iss, cnf. meta: vct_values. trusted_authorities: x509_san_dns and x509_san_uri are compared with the iss claim; aki is read from metadata, which parse does not fill, so it never matches |
| `OpenDIDVCCredentialAdapter` | opendid_vc | Parses the VP JSON and uses only the first VC. Claims are keyed by claim code, each value being the whole claim object (code, caption, type, format, hideValue, value); matching uses path[0] as the code and compares the claim value. Metadata: credential_schema_id, credential_schema_type, issuer, holder, vc_types. meta: credential_schema_id_values. trusted_authorities: x509_san_dns and x509_san_uri are compared with issuer |
| `MDocCredentialAdapter` | mso_mdoc, mso_mdoc-did | Uses the first document of the DeviceResponse; mso_mdoc-did if IssuerAuth carries a kid. Claims: namespace → {elementIdentifier: value} (namespace → {_info} if no values were disclosed); matching by namespace + claim_name ("namespace.claimName") or path. Metadata: docType, version, status. meta: doctype_value. trusted_authorities: x509_san_dns, x509_san_uri and aki are read from metadata keys that parse does not fill, so they never match |

<br>

## 2.4 JWSSigner

### Declaration

```java
public interface JWSSigner {
    byte[] sign(String signingInput) throws OID4VPException;
}
```

### Description
`Signs a JWS signing input (base64url(header).base64url(payload)) and returns the raw JWS signature bytes. SignedJWT.sign calls it.`

### Implementations

`ECDSASigner` and `RSASSASigner` implement `JWSSigner` (this section). Their only additional public members are the constructors below. sign throws OID4VPException with ERR_CODE_JWS_SIGN_FAILED, ERR_CODE_JWS_INVALID_KEY, ERR_CODE_JWS_INVALID_FORMAT or ERR_CODE_CRYPTO_ALGORITHM_NOT_AVAILABLE.

| Constructor | Description |
|-------------|-------------|
| `ECDSASigner(PrivateKey privateKey)` | ES256 with SHA256withECDSA; a DER signature is converted to 64-byte P1363. Expects a P-256 key; a null or unsuitable key fails in sign with ERR_CODE_JWS_INVALID_KEY |
| `ECDSASigner(CompactSigner compactSigner, String keyId)` | Hashes the signing input with SHA-256 and calls compactSigner.sign(keyId, hash) (see 2.1). A null signer or blank keyId throws a RuntimeException wrapping OID4VPException (ERR_CODE_JWS_INVALID_KEY) |
| `RSASSASigner(RSAPrivateKey privateKey)` | RS256 with SHA256withRSA; the signature is normalized to the modulus length |

### Usage
```java
SignedJWT jwt = new SignedJWT(Map.of("alg", "ES256", "typ", "oauth-authz-req+jwt"), payload);
jwt.sign(new ECDSASigner(ecPrivateKey));
String jws = jwt.serialize();
```

<br>

## 2.5 OID4VPRepository

### Declaration

```java
public interface OID4VPRepository {
    Optional<OID4VPConfigDto> findByType(String type);
    Optional<OID4VPConfigDto> findById(Long id);
    List<OID4VPConfigDto> findAll();
    OID4VPConfigDto save(OID4VPConfigDto dto);
    void deleteById(Long id);
    boolean existsByType(String type);
    long count();
}
```

### Description
`Storage interface for configuration records (OID4VPConfigDto). The SDK reads the Verifier configuration from the record whose type is "OID4VP". Implement it with JPA, files, etc.; InMemoryOID4VPRepository is the default implementation.`

### Method Contract

| Method | Contract | SDK Caller |
|--------|----------|------------|
| `findByType(String type)` | Optional.empty() if not found; do not throw | VerifierConfigService.init (at startup, type "OID4VP"), getOID4VPConfig, reloadConfig, saveOID4VPConfig |
| `findById(Long id)` | Optional.empty() if not found; do not throw | ConfigService.getConfigById, updateConfig, deleteConfig |
| `findAll()` | All records; an empty list, not null, if there are none | ConfigService.getAllConfigs |
| `save(OID4VPConfigDto dto)` | Insert when id is null (assign id, set createdAt), otherwise update (type may change); set updatedAt; return the saved DTO with its id | VerifierConfigService.saveOID4VPConfig, ConfigService.createConfig, updateConfig |
| `deleteById(Long id)` | Delete; no-op if not found | ConfigService.deleteConfig |
| `existsByType(String type)` | true if a record of the type exists | ConfigService.createConfig, updateConfig |
| `count()` | Number of records | Not called by the SDK |

`InMemoryOID4VPRepository` implements `OID4VPRepository` (this section). It starts empty, keeps records in `ConcurrentHashMap`s by ID and by type, assigns IDs from 1 and sets createdAt and updatedAt. Data is lost on restart and is not shared between instances. Because it starts empty, `VerifierConfigService` cannot start with the default bean alone; register a bean that already holds the configuration.

### Usage
```java
@Bean
public OID4VPRepository oid4vpRepository() throws IOException {
    InMemoryOID4VPRepository repository = new InMemoryOID4VPRepository();
    repository.save(OID4VPConfigDto.builder()
        .type("OID4VP")
        .config(Files.readString(Path.of("config/oid4vp-config.json")))
        .build());
    return repository;
}
```

<br>

## 2.6 DCQLScopeMappingRepository

### Declaration

```java
public interface DCQLScopeMappingRepository {
    Optional<DCQLScopeMappingDto> findById(Long id);
    Optional<DCQLScopeMappingDto> findByScope(String scope);
    List<DCQLScopeMappingDto> findAllEnabled();
    List<DCQLScopeMappingDto> findAll();
    DCQLScopeMappingDto save(DCQLScopeMappingDto dto);
    void deleteById(Long id);
    void deleteByScope(String scope);
    boolean existsByScope(String scope);
    long count();
}
```

### Description
`Storage interface for scope → DCQL query mappings (DCQLScopeMappingDto) used by ScopeToDCQLMapperService. Implement it with JPA, files, etc.; InMemoryDCQLScopeMappingRepository is the default implementation.`

### Method Contract

| Method | Contract | SDK Caller |
|--------|----------|------------|
| `findById(Long id)` | Optional.empty() if not found; do not throw | ScopeToDCQLMapperService.getScopeMappingById, updateScopeMappingById, deleteScopeMappingById, toggleEnabledById |
| `findByScope(String scope)` | Optional.empty() if not found; do not throw | ScopeToDCQLMapperService.saveScopeMapping, setEnabled |
| `findAllEnabled()` | Mappings with enabled == true (null counts as disabled); an empty list if none | ScopeToDCQLMapperService.init (at startup), reloadMappings, getScopeMappings, and after each CRUD change |
| `findAll()` | All mappings, including disabled ones | ScopeToDCQLMapperService.getAllScopeMappings |
| `save(DCQLScopeMappingDto dto)` | Insert when id is null (assign id, set createdAt), otherwise update; when the scope changes, the old scope must no longer be found. Set updatedAt; return the saved DTO with its id | ScopeToDCQLMapperService.saveScopeMapping, setEnabled, createScopeMapping, updateScopeMappingById, toggleEnabledById |
| `deleteById(Long id)` | Delete; no-op if not found | ScopeToDCQLMapperService.deleteScopeMappingById |
| `deleteByScope(String scope)` | Delete; no-op if not found | ScopeToDCQLMapperService.deleteScopeMapping |
| `existsByScope(String scope)` | true if a mapping for the scope exists | ScopeToDCQLMapperService.createScopeMapping, updateScopeMappingById |
| `count()` | Number of mappings | Not called by the SDK |

`InMemoryDCQLScopeMappingRepository` implements `DCQLScopeMappingRepository` (this section). It starts empty, so scope requests fail until mappings are created. It keeps mappings in `ConcurrentHashMap`s by ID and by scope, assigns IDs from 1 and sets createdAt and updatedAt. When save changes the scope of an existing mapping, the old scope key stays in its scope index. Data is lost on restart and is not shared between instances.

<br>

# 3. Data Classes

## 3.1 ServiceResult

### Declaration

```java
@Getter
@Builder
public class ServiceResult<T> {
    private boolean success;
    private T data;
    private String errorCode;
    private String errorDescription;
    private String state;
    private int httpStatus;
    private String contentType;
}
```

### Factory Methods

| Method | Description |
|--------|-------------|
| `success(T data)` | Create success result (HTTP 200) |
| `success(T data, String contentType)` | Create success result (custom Content-Type) |
| `badRequest(String errorCode, String errorDescription)` | Create 400 error result |
| `notFound(String errorCode, String errorDescription)` | Create 404 error result |
| `serverError(String errorCode, String errorDescription)` | Create 500 error result |
| `success()` | Create success result without data (HTTP 200) |
| `failure(int httpStatus, String errorCode, String errorDescription)` | Create error result with the given HTTP status |
| `failure(int httpStatus, String errorCode, String errorDescription, String state)` | Create error result with the given HTTP status and state |

<br>

## 3.2 VerificationSession

### Declaration

```java
@Data
public class VerificationSession {
    private String transactionId;
    private String state;
    private String nonce;
    private String dcqlQuery;
    private String responseMode;
    private String requestId;
    private String status = "CREATED";
    private String clientMetadata;
    private Long requestUriFetchedAt;
    private Long createdAt;
    private Long expiresAt;
    private Long updatedAt;
    private String vpToken;
}
```

### Property

| Parameter | Type | Description | **M/O** |
|-----------|------|-------------|---------|
| transactionId | String | Transaction identifier | M |
| state | String | State parameter | M |
| nonce | String | Nonce value | M |
| dcqlQuery | String | DCQL query JSON | M |
| responseMode | String | Response mode | M |
| requestId | String | Request identifier | M |
| status | String | Session status (CREATED, REQUEST_FETCHED, COMPLETED, FAILED, EXPIRED). Default CREATED | M |
| clientMetadata | String | Merged client metadata JSON | O |
| requestUriFetchedAt | Long | Time the request_uri was fetched (epoch ms). Non-null means already used | O |
| createdAt | Long | Creation time (epoch ms), used for the TTL check | M |
| expiresAt | Long | Time the session was found expired (epoch ms) | O |
| updatedAt | Long | Update time. Not set by the SDK | O |
| vpToken | String | VP Token encrypted by VPTokenEncryptor, set after successful verification | O |

<br>

## 3.3 VerificationConfig

### Declaration

```java
@Getter
@Builder
public class VerificationConfig {
    private final String issuerPublicKey;
    private final String holderPublicKey;
    private final String clientId;
    private final String nonce;
}
```

### Property

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| issuerPublicKey | String | Base64 encoded issuer compressed public key | M | |
| holderPublicKey | String | Base64 encoded holder compressed public key | O | Extracted from cnf.jwk if null |
| clientId | String | Verifier's Client ID | M | For aud claim verification |
| nonce | String | Expected Nonce value | M | |

<br>

## 3.4 DCQLQuery

### Declaration

```java
@Data
@Builder
public class DCQLQuery {
    private List<CredentialQuery> credentials;
    private List<CredentialSet> credentialSets;
    private List<Map<String, Object>> transactionData;

    @Data
    @Builder
    public static class CredentialQuery {
        private String id;
        private String format;
        private Map<String, Object> meta;
        private List<ClaimQuery> claims;
        private List<List<String>> claimSets;          // array of arrays of claim query IDs
        private List<TrustedAuthority> trustedAuthorities;
        private String purpose;
        private Boolean multiple;                       // allow multiple credentials for this query
        private Boolean requireCryptographicHolderBinding;
    }

    @Data
    @Builder
    public static class ClaimQuery {
        private String id;
        private List<Object> path;      // For JSON-based credentials (SD-JWT, W3C VC)
        private String namespace;        // For mdoc: e.g., "org.iso.18013.5.1"
        private String claimName;        // For mdoc: e.g., "family_name"
        private String purpose;
        private List<Object> values;
        private Object value;
        private Object max;
        private Object min;
    }

    @Data
    @Builder
    public static class TrustedAuthority {
        private String type;             // "aki", "etsi_tl", "openid_federation", "x509_san_dns", "x509_san_uri"
        private List<String> values;
    }

    @Data
    @Builder
    public static class CredentialSet {
        private String id;
        private List<List<String>> options;  // each option is a list of credential IDs
        private Boolean required;            // defaults to true per spec
        private String purpose;
    }
}
```

<br>

## 3.5 ParsedCredential

### Declaration

```java
@Getter
@Builder
public class ParsedCredential {
    private final String format;
    private final String rawCredential;
    private final Map<String, Object> baseClaims;
    private final Map<String, Object> allClaims;
    private final Map<String, Object> metadata;
    private final Object nativeCredential;
}
```

### Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getClaim(String claimName)` | Object | Retrieve specific claim value |
| `hasClaim(String claimName)` | boolean | Check claim existence |
| `getMetadataValue(String key)` | Object | Retrieve metadata value |
| `getNativeCredentialAs(Class<T> type)` | T | Cast native Credential |

<br>

## 3.6 OID4VPConfig

### Declaration

```java
@Data
public class OID4VPConfig {
    private String baseUrl;
    private String clientName;
    private String invocationScheme;   // default: "openid4vp://"
    private ClientId clientId;
    private Session session;
    private Endpoints endpoints;
    private ClientMetadata clientMetadata;
    private Crypto crypto;
    private Encryption encryption;
    private Verification verification;

    @Data
    public static class ClientId {
        private String scheme;  // e.g., "decentralized_identifier"
        private String value;   // e.g., "did:omn:verifier"
    }

    @Data
    public static class Session {
        private long sessionTtl;  // default: 300000ms
    }

    @Data
    public static class Endpoints {
        private String response;          // default: "/oid4vp/response"
        private String request;           // default: "/oid4vp/request"
        private String fragmentCallback;  // default: "/oid4vp/fragment/callback"
    }

    @Data
    public static class ClientMetadata {
        private Map<String, Object> vpFormatsSupported;  // default: empty map
    }

    @Data
    public static class Crypto {
        private String vpTokenEncryptionKey;
    }

    @Data
    public static class Encryption {
        private String alg;  // default: "ECDH-ES"
        private String enc;  // default: "A256GCM"
    }

    @Data
    public static class Verification {
        private boolean skipX5cChainValidation;   // default: false
        private boolean enforceClaimConstraints;  // default: false
    }
}
```

The JSON property names are the field names above (for example `{"baseUrl": "...", "clientId": {"scheme": "...", "value": "..."}}`).

### Property

| Parameter | Type | Description | **M/O** | **Note** |
|-----------|------|-------------|---------|----------|
| baseUrl | String | Public base URL of the Verifier | M | Prefix of the response, request and fragment callback URLs |
| clientName | String | client_name of the client metadata | O |  |
| invocationScheme | String | Scheme of the Authorization Request URI | O | Default "openid4vp://" |
| clientId.scheme | String | Client identifier prefix (decentralized_identifier, x509_san_dns, etc.) | M |  |
| clientId.value | String | Client identifier value | M | client_id = scheme + ":" + value |
| session.sessionTtl | long | Session lifetime in milliseconds | O | Default 300000 |
| endpoints.response | String | Path of the response endpoint | O | Default "/oid4vp/response" |
| endpoints.request | String | Path of the request_uri endpoint | O | Default "/oid4vp/request" |
| endpoints.fragmentCallback | String | Path of the fragment callback | O | Default "/oid4vp/fragment/callback" |
| clientMetadata.vpFormatsSupported | Map\<String, Object\> | vp_formats_supported of the client metadata | O | Default empty map |
| crypto.vpTokenEncryptionKey | String | Base64 32-byte AES key for stored VP Tokens | M | VPTokenEncryptor fails without it. Generate with VPTokenEncryptor.generateKey() |
| encryption.alg | String | JWE alg advertised by the application | O | Default "ECDH-ES" |
| encryption.enc | String | JWE enc advertised by the application | O | Default "A256GCM" |
| verification.skipX5cChainValidation | boolean | true skips signature verification of x5c-based credentials entirely | O | Default false |
| verification.enforceClaimConstraints | boolean | true checks DCQL claim constraints (values, value, min, max) | O | Default false |

### Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getResponseUrl()` | String | baseUrl + endpoints.response |
| `getRequestUrl()` | String | baseUrl + endpoints.request |
| `getFragmentCallbackUrl()` | String | baseUrl + endpoints.fragmentCallback |
| `buildClientId()` | String | clientId.scheme + ":" + clientId.value (e.g. "decentralized_identifier:did:example:verifier") |

`encryption` holds the values the application advertises for encrypted Authorization Responses (`direct_post.jwt`). `JweResponseDecryptor` always requires `ECDH-ES` with `A256GCM` regardless of these values, so keep them at the defaults.

<br>

## 3.7 DCQLResult

### Declaration

```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DCQLResult {
    private boolean success;
    private String message;
    private List<Map<String, Object>> data;
    private boolean valid;
    private Integer credentialCount;
    private Integer credentialSetCount;
}
```

Returned by `OID4VPHelperService.convertValidationResult` (1.5.18).

### Property

| Parameter | Type | Description | **M/O** |
|-----------|------|-------------|---------|
| success | boolean | true if validation succeeded | M |
| message | String | Validation message including errors or warnings | M |
| data | List\<Map\<String, Object\>\> | Additional data. Not set by convertValidationResult | O |
| valid | boolean | Same as ValidationResult.isValid() | M |
| credentialCount | Integer | Number of credential queries | M |
| credentialSetCount | Integer | Number of credential sets. Not set by convertValidationResult | O |

<br>

## 3.8 DCQLScopeMappingDto

### Declaration

```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DCQLScopeMappingDto {
    private Long id;
    private String scope;
    private String dcqlQuery;
    private String description;
    @Builder.Default
    private Boolean enabled = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
```

Record type of `DCQLScopeMappingRepository` (2.6).

### Property

| Parameter | Type | Description | **M/O** |
|-----------|------|-------------|---------|
| id | Long | Mapping ID, assigned by the repository on insert | O |
| scope | String | Scope value (unique) | M |
| dcqlQuery | String | DCQL query JSON | M |
| description | String | Description | O |
| enabled | Boolean | Whether the mapping is used. Builder default true | M |
| createdAt | LocalDateTime | Creation time, set by the repository | O |
| updatedAt | LocalDateTime | Update time, set by the repository | O |

<br>

## 3.9 OID4VPConfigDto

### Declaration

```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OID4VPConfigDto {
    private Long id;
    private String type;
    private String config;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
```

Record type of `OID4VPRepository` (2.5).

### Property

| Parameter | Type | Description | **M/O** |
|-----------|------|-------------|---------|
| id | Long | Record ID, assigned by the repository on insert | O |
| type | String | Record type (unique). The SDK reads "OID4VP" | M |
| config | String | OID4VPConfig JSON | M |
| createdAt | LocalDateTime | Creation time, set by the repository | O |
| updatedAt | LocalDateTime | Update time, set by the repository | O |

<br>

## 3.10 ClientMetadata

### Declaration

```java
@Data
@Builder
public class ClientMetadata {
    @JsonProperty("client_name")
    private String clientName;

    @JsonProperty("vp_formats_supported")
    private Map<String, Object> vpFormatsSupported;
}
```

`org.omnione.did.oid4vc.oid4vp.dto.ClientMetadata`, returned by `ClientMetadataService.createClientMetadata` (1.9.1). It is a different class from `OID4VPConfig.ClientMetadata`.

### Property

| Parameter | Type | Description | **M/O** |
|-----------|------|-------------|---------|
| clientName | String | client_name | O |
| vpFormatsSupported | Map\<String, Object\> | vp_formats_supported | M |

<br>

# 4. Auxiliary Utilities

Auxiliary classes that help the SDK implementation. If a main API does the same job, using the main API is recommended.

## 4.1 MultibaseUtils

Static methods; the class cannot be instantiated.

| Method | Description |
|--------|-------------|
| `static byte[] decodeMultibase(String multibase) throws OID4VPException` | Decodes "z" (base58btc) or "m" (standard Base64). ERR_CODE_GENERAL_NULL_PARAMETER for null or empty input, ERR_CODE_CRYPTO_UNSUPPORTED_FORMAT for other prefixes; invalid Base64 throws IllegalArgumentException |
| `static byte[] decodeBase58(String input) throws OID4VPException` | Decodes Base58 (Bitcoin alphabet), keeping leading zero bytes. Empty array for null or empty input; ERR_CODE_CRYPTO_DECODE_FAILED for invalid characters |
| `static byte[] uncompressPublicKey(byte[] compressedKey) throws OID4VPException` | Converts a 33-byte compressed P-256 key to 65 bytes (0x04, X, Y); a 65-byte key starting with 0x04 is returned as is. ERR_CODE_GENERAL_NULL_PARAMETER, ERR_CODE_CRYPTO_INVALID_KEY_LENGTH or ERR_CODE_JWS_INVALID_KEY (bad prefix). The point is not checked to be on the curve |
| `static byte[] toFixedLengthBytes(BigInteger value, int length)` | Returns the unsigned big-endian bytes of value padded or truncated on the left to length |

<br>

## 4.2 JwkUtils

Static methods; the class cannot be instantiated. Used by AuthorizationService for the jwk header.

| Method | Description |
|--------|-------------|
| `static Map<String, Object> buildJwkFromMultibase(String publicKeyMultibase, String keyId) throws OID4VPException` | Builds {kty: EC, crv: P-256, x, y, kid} from a multibase compressed P-256 key; kid is omitted if keyId is null or empty. Errors of MultibaseUtils are thrown as they are |
| `static Map<String, Object> buildJwkFromMultibase(String publicKeyMultibase) throws OID4VPException` | Same as above without kid |

<br>

## 4.3 DCQLPathProcessor

Static helpers for DCQL claim paths (lists of strings, integers and null). DCQLQueryValidator uses isValidPath.

| Method | Description |
|--------|-------------|
| `static boolean isIndexBasedPath(List<Object> path)` | true if path has exactly one element and it is an Integer |
| `static Integer extractIndex(List<Object> path)` | The index of an index-based path, otherwise null |
| `static String pathToClaimName(List<Object> path)` | Joins the elements with "." (null becomes "*"); null if path is empty or has another element type |
| `static boolean isValidPath(List<Object> path)` | true if path is non-empty and every element is a String, an Integer or null |
| `static Object navigatePath(Object root, List<Object> path)` | Follows map keys, list indexes and null wildcards (results flattened into a list); null if not found |

<br>

## 4.4 ClaimMatchingHelper

Static helpers used by the JSON-based adapters (and as the path fallback of the mdoc adapter). Useful when implementing a CredentialAdapter.

| Method | Description |
|--------|-------------|
| `static Set<String> extractMatchingClaimsByPath(Map<String, Object> allClaims, List<DCQLQuery.ClaimQuery> claimQueries)` | Names of the claims matched by path ("name", "a.b", "a[0]"); all top-level names if claimQueries is null or empty. Queries without a path, or whose path does not start with a String, are skipped |
| `static boolean meetsConditions(DCQLQuery.ClaimQuery claimQuery, Object actualValue)` | false if actualValue is null; otherwise checks values (contains, Java equals), value (equals), and min and max (numbers or strings; other type combinations pass) |

<br>

## 4.5 RequestObjectBuilder

The class has no public method that produces a request object (its build method is private), so an instance cannot be used outside the SDK. Use AuthorizationService.getAuthorizationRequest or SignedJWT with a JWSSigner instead.

| Method | Description |
|--------|-------------|
| `RequestObjectBuilder(PrivateKey verifierPrivateKey, String verifierId)` | Null key or blank verifierId throws a RuntimeException wrapping OID4VPException (ERR_CODE_GENERAL_INVALID_PARAMETER) |
| `RequestObjectBuilder(CompactSigner compactSigner, String keyId, String keyAlgorithm, String verifierId)` | Null or blank arguments throw a RuntimeException wrapping OID4VPException (ERR_CODE_GENERAL_INVALID_PARAMETER) |

<br>
