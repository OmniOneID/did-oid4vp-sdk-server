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

- 주제: OID4VP SDK Server API
- 작성: 이수현
- 일자: 2026-11-09
- 버전: v3.0.0

| 버전   | 일자       | 변경 내용                 |
| ------ | ---------- | -------------------------|
| v1.0.0 | 2026-01-30 | 초기 작성                 |
| v1.0.0 | 2026-10-28 | 암호화 응답(direct_post.jwt)용 `encryption` 설정 추가 |
| v3.0.0 | 2026-11-03 | 문서 버전을 SDK 버전에 맞춤 |
| v3.0.0 | 2026-11-09 | 공개 API 전체 문서화, 시그니처 정정 |


<div style="page-break-after: always;"></div>

# 목차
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
- [4. 보조 유틸리티](#4-보조-유틸리티)
    - [4.1 MultibaseUtils](#41-multibaseutils)
    - [4.2 JwkUtils](#42-jwkutils)
    - [4.3 DCQLPathProcessor](#43-dcqlpathprocessor)
    - [4.4 ClaimMatchingHelper](#44-claimmatchinghelper)
    - [4.5 RequestObjectBuilder](#45-requestobjectbuilder)

<div style="page-break-after: always;"></div>

## 개요

본 문서는 **OpenID for Verifiable Presentations (OID4VP)** 프로토콜을 구현하기 위한 Server SDK API를 정의합니다.
Verifier 서버 개발자가 VP(Verifiable Presentation) 검증 기능을 쉽게 구현할 수 있도록 지원합니다.

> `source/verifier-example-server/src` 아래의 `com.example` 클래스는 예제 Verifier 애플리케이션(루트 Gradle 프로젝트)의 코드입니다. SDK jar(`did-oid4vp-sdk-server` 하위 프로젝트)에 들어가지 않으며 이 문서에서 다루지 않습니다.

### 주요 기능
- Authorization Request 생성 및 서명 (RFC9101 JAR 지원)
- DCQL(Digital Credentials Query Language) 기반 Credential 요청
- VP Token 수신 및 검증 (SD-JWT, mDoc 등 다중 포맷 지원)
- 세션 관리 및 상태 추적

### Spring 연동
- 서비스는 `org.omnione.did.oid4vc` 아래의 Spring 빈(`@Service`, `@Component`)이며 SDK jar는 자동 설정을 등록하지 않습니다. 서비스, `OID4VPRepositoryAutoConfiguration`(1.16), formatter SDK의 `VPTokenVerifier` 빈이 등록되도록 컴포넌트 스캔에 `org.omnione.did`를 넣습니다(예: `@ComponentScan({"org.example.verifier", "org.omnione.did"})`). `ObjectMapper` 빈도 필요합니다(Spring Boot가 제공).
- 시작 전에 `OID4VPRepository`에 `crypto.vpTokenEncryptionKey`를 포함한 `OID4VPConfig` JSON을 type `OID4VP` 레코드로 넣어 두어야 합니다. 없으면 빈 생성 중 `VerifierConfigService`나 `VPTokenEncryptor`가 실패합니다.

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
`OID4VP 검증 요청을 초기화합니다. DCQL 쿼리를 직접 받거나 scope로 찾아 검증한 뒤 VerificationSession을 만들고 Authorization Request 정보를 반환합니다.`

- 성공 시 `data`에는 항상 `transaction_id`, `request_id`, `state`, `nonce`, `response_mode`, `dcql_validated`, `credential_count`, `query_source`(`direct` 또는 `scope`), `use_request_uri`, `client_id`, `client_metadata`가 들어갑니다. scope를 사용했으면 `scope`와 `mapped_dcql`도 들어갑니다.
- 모드별 키: `dc_api`이면 `dc_api_request`와 `method=dc_api`, useRequestUri가 true이면 `authorization_request_uri`, `request_uri`, `method=by_reference`, 그 밖에는 `authorization_request_uri`, `request_uri`, `method=by_value`입니다.
- 실패는 예외가 아니라 결과로 돌려줍니다: 400 `invalid_request`(두 파라미터 모두 없음, DCQL JSON 오류, DCQLQueryValidator 오류), 400 `invalid_scope`(매핑 없음), 500 `server_error`. `OID4VPException`은 여러 scope를 병합할 때 credential ID나 claim ID가 겹치는 경우에만 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| dcqlQuery | String | DCQL 쿼리 JSON 문자열 | O | scope가 비어 있을 때 사용. 둘 다 주면 scope 우선 |
| scope | String | ScopeToDCQLMapperService로 매핑할 공백 구분 scope 값 | O | dcqlQuery와 scope 중 하나 이상 필수 |
| responseMode | String | 응답 모드 (direct_post, direct_post.jwt, fragment, dc_api 등) | M | 검증 없이 세션에 저장 |
| clientMetadata | String | 기본 클라이언트 메타데이터 위에 깊은 병합할 JSON 객체 | O | JSON이 잘못되면 경고 로그만 남기고 버림 |
| useRequestUri | boolean | true: by_reference(request_uri), false: by_value | M | responseMode가 dc_api이면 무시 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| ServiceResult\<Map\<String, Object\>\> | 초기화 결과 | M | [Link](#31-serviceresult) |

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

// DCQL 쿼리로 초기화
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
`by_reference(request_uri) 방식의 Authorization Request 정보를 응답 맵에 넣습니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| response | Map\<String, Object\> | 값을 넣을 맵 | M | 그대로 수정됨 |
| requestId | String | 세션의 요청 식별자 | M |  |
| responseMode | String | 응답 모드 | O | 사용하지 않음 |
| config | OID4VPConfig | Verifier 설정 | M | [Link](#36-oid4vpconfig) |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`모든 요청 파라미터를 쿼리 문자열에 담은 by_value Authorization Request URI를 응답 맵에 넣습니다.`

URI에는 response_type, client_id, response_mode, nonce, state, response_uri 또는 redirect_uri, dcql_query, client_metadata가 URL 인코딩되어 들어갑니다. 맵에 넣는 `request_uri` 값은 baseUrl + getRequestUrl() + "/" + requestId로 만들어 baseUrl이 두 번 들어갑니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| response | Map\<String, Object\> | 값을 넣을 맵 | M | 그대로 수정됨 |
| requestId | String | 요청 식별자 | M |  |
| responseMode | String | 응답 모드 | M | direct_post, direct_post.jwt: response_uri. fragment: redirect_uri = fragment 콜백 URL. 그 밖: redirect_uri = 응답 URL |
| nonce | String | Nonce | M |  |
| state | String | State | M |  |
| parsedDcqlQuery | String | DCQL 쿼리 JSON | M | 압축 후 인코딩 |
| mergedClientMetadataJson | String | 병합된 클라이언트 메타데이터 JSON | O | null이면 "{}" |
| config | OID4VPConfig | Verifier 설정 | M | [Link](#36-oid4vpconfig) |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`서명하지 않은 Digital Credentials API 요청 객체(OID4VP Appendix A.3.1)를 응답 맵에 넣습니다.`

`dc_api_request`에는 response_type=vp_token, response_mode=dc_api, dcql_query, client_metadata가 들어갑니다. client_id, nonce, state, response_uri는 넣지 않습니다. `method`는 dc_api입니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| response | Map\<String, Object\> | 값을 넣을 맵 | M | 그대로 수정됨 |
| nonce | String | Nonce | O | 요청에 넣지 않음 |
| state | String | State | O | 요청에 넣지 않음 |
| parsedDcqlQuery | String | DCQL 쿼리 JSON | M | 객체로 넣고, 파싱 실패 시 문자열로 넣음 |
| mergedClientMetadataJson | String | 병합된 클라이언트 메타데이터 JSON | O | null 또는 공백이면 생략 |
| config | OID4VPConfig | Verifier 설정 | O | 사용하지 않음 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
// 브라우저의 navigator.credentials.get()에 dcApiRequest를 전달
```

<br>

### 1.1.5 deepMerge

### Class Name
`InitiationService`

### Function Name
`deepMerge`

### Function Introduction
`source를 target에 깊은 병합합니다. 중첩 맵은 재귀적으로 병합하고 그 밖의 값은 source 값으로 덮어씁니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| target | Map\<String, Object\> | 병합 대상 맵 | M | 그대로 수정되므로 수정 가능한 맵이어야 함 |
| source | Map\<String, Object\> | 병합할 맵 | M | null이면 NullPointerException |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`requestId에 해당하는 세션의 RFC9101 규격 JWS(ES256) Authorization Request를 CompactSigner로 서명해 생성합니다.`

- requestId로 세션을 찾습니다. 세션이 없거나 만료되었으면 404 `invalid_request_uri`, 이미 조회한 request_uri이면 400 `invalid_request_uri`를 돌려줍니다(1회용).
- 성공하면 `requestUriFetchedAt`을 기록하고 세션 상태를 REQUEST_FETCHED로 바꿔 저장합니다. 결과 Content-Type은 `application/oauth-authz-req+jwt`입니다.
- 서명에 실패하면 500 `invalid_request`, JSON 처리에 실패하면 500 `processing_error`를 돌려줍니다.
- JWS 헤더: `alg=ES256`, `typ=oauth-authz-req+jwt`, `kid=verificationMethod`, `jwk`(publicKeyMultibase로 만들고 `kid=verificationMethod`). 페이로드에 `iat` 클레임을 넣습니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| requestId | String | 요청 식별자(request_uri 경로 값) | M |  |
| compactSigner | CompactSigner | 서명 인터페이스 | M | [Link](#21-compactsigner). keyId로 verificationMethod의 fragment를 받음 |
| verificationMethod | String | 서명 키의 DID URL(fragment 포함) | M | "#" 필수. JWS kid로 쓰고 "#" 뒤가 키 ID |
| publicKeyMultibase | String | 서명 키의 Multibase 압축 P-256 공개키 | M | "z"(base58btc) 또는 "m"(base64). jwk 헤더용 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| ServiceResult\<String\> | JWS 문자열 | M | Content-Type: application/oauth-authz-req+jwt |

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

PrivateKey signingKey = ...; // 애플리케이션이 관리하는 "assert" 키의 P-256 개인키
CompactSigner signer = (keyId, hash) -> {
    Signature sig = Signature.getInstance("NONEwithECDSA"); // hash는 이미 SHA-256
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
    // result.getContentType()과 함께 JWS 반환
}
```

<br>

### 1.2.2 getAuthorizationRequest (PrivateKey)

### Class Name
`AuthorizationService`

### Function Name
`getAuthorizationRequest`

### Function Introduction
`PrivateKey를 직접 사용하여 RFC9101 규격의 JWS(ES256) Authorization Request를 생성합니다.`

- requestId로 세션을 찾습니다. 세션이 없거나 만료되었으면 404 `invalid_request_uri`, 이미 조회한 request_uri이면 400 `invalid_request_uri`를 돌려줍니다(1회용).
- 성공하면 `requestUriFetchedAt`을 기록하고 세션 상태를 REQUEST_FETCHED로 바꿔 저장합니다. 결과 Content-Type은 `application/oauth-authz-req+jwt`입니다.
- 서명에 실패하면 500 `invalid_request`, JSON 처리에 실패하면 500 `processing_error`를 돌려줍니다.
- JWS 헤더: `alg=ES256`, `typ=oauth-authz-req+jwt`, `kid=verificationMethod`, `jwk`(publicKeyMultibase로 만듦). 1.2.1과 달리 `jwk.kid`는 "#" 뒤 부분만 들어갑니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| requestId | String | 요청 식별자 | M |  |
| privateKey | PrivateKey | 서명용 개인키 | M | EC P-256 키(alg는 ES256 고정) |
| verificationMethod | String | 서명 키의 DID URL(fragment 포함) | M | "#" 필수. JWS kid로 쓰고 "#" 뒤가 키 ID |
| publicKeyMultibase | String | 서명 키의 Multibase 압축 P-256 공개키 | M | "z"(base58btc) 또는 "m"(base64). jwk 헤더용 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| ServiceResult\<String\> | JWS 문자열 | M | Content-Type: application/oauth-authz-req+jwt |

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
`Wallet의 Authorization Response를 받습니다. Wallet 오류가 있으면 그대로 돌려주고, 없으면 OID4VPHelperService.handleVPToken으로 VP Token을 검증합니다.`

이 메서드는 신뢰 루트 인증서를 넘기지 않으므로 `verification.skipX5cChainValidation`이 true가 아니면 x5c 기반 credential은 실패합니다. x5c 기반 credential은 trustedRoots를 받는 OID4VPHelperService.handleVPToken을 사용합니다. 예상하지 못한 런타임 오류는 500 `processing_error`로 돌려줍니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token 맵 (credential query ID → credentials) | O | parseVPToken 결과. null 또는 빈 맵이면 400 invalid_request |
| issuerPublicKeys | List\<String\> | Base64 인코딩된 발급자 공개키 목록 | M | kid 기반 credential마다 하나, 평탄화 순서 |
| holderPublicKeys | List\<String\> | Base64 인코딩된 보유자 공개키 목록 | O | null 가능 |
| state | String | State 파라미터 | M |  |
| error | String | 오류 코드 | O | null이 아니면 400 결과로 반환 |
| errorDescription | String | 오류 설명 | O | 결과에는 HTML 이스케이프해 넣음 |
| httpMethod | String | HTTP 메서드 | M | 로그에만 사용 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| ServiceResult\<Map\<String, Object\>\> | 검증 결과 | M | 1.5.21 참조 |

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
    Object redirectUri = result.getData().get("redirect_uri"); // callback_url이 있을 때만 존재
}
```

<br>

### 1.2.4 getAuthorizationRequest (x5c)

### Class Name
`AuthorizationService`

### Function Name
`getAuthorizationRequest`

### Function Introduction
`kid와 jwk 대신 x5c 인증서 체인을 헤더에 넣은 RFC9101 규격 JWS(ES256) Authorization Request를 생성합니다. x509_san_dns client ID scheme에서 사용합니다.`

- requestId로 세션을 찾습니다. 세션이 없거나 만료되었으면 404 `invalid_request_uri`, 이미 조회한 request_uri이면 400 `invalid_request_uri`를 돌려줍니다(1회용).
- 성공하면 `requestUriFetchedAt`을 기록하고 세션 상태를 REQUEST_FETCHED로 바꿔 저장합니다. 결과 Content-Type은 `application/oauth-authz-req+jwt`입니다.
- 서명에 실패하면 500 `invalid_request`, JSON 처리에 실패하면 500 `processing_error`를 돌려줍니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| requestId | String | 요청 식별자 | M |  |
| privateKey | PrivateKey | 리프 인증서의 개인키 | M | EC P-256 키 |
| x5cCertChain | List\<String\> | 인증서 체인(리프 우선, Base64 DER) | M | 검증 없이 헤더에 그대로 넣음 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| ServiceResult\<String\> | JWS 문자열 | M | Content-Type: application/oauth-authz-req+jwt |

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
`세션으로 Authorization Request 파라미터 맵을 만듭니다. 만료 확인, 서명, 세션 변경은 하지 않습니다.`

response_uri는 direct_post, direct_post.jwt, dc_api에서 쓰고, redirect_uri는 fragment이면 fragment 콜백 URL, 그 밖에는 응답 URL입니다. client_metadata는 세션에 병합된 메타데이터를 쓰고, 없으면 ClientMetadataService의 기본 메타데이터를 씁니다. 저장된 DCQL 쿼리나 클라이언트 메타데이터가 올바른 JSON이 아니면 JsonProcessingException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| session | VerificationSession | 검증 세션 | M | [Link](#32-verificationsession) |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | Authorization Request 파라미터 | M | response_type, client_id, response_mode, nonce, state, response_uri 또는 redirect_uri, dcql_query, client_metadata |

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
`Authorization Request 파라미터를 CompactSigner로 서명해 RFC9101 Request Object(JWS, ES256)를 만듭니다.`

실패(서명자나 키가 null, "#"가 없는 verificationMethod, 잘못된 공개키, 서명 오류)는 모두 ERR_CODE_AUTH_SIGN_FAILED의 OID4VPException으로 던집니다. authRequest 복사본에 `iat` 클레임(초)을 넣습니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| authRequest | Map\<String, Object\> | Authorization Request 파라미터 | M | buildAuthorizationRequest 결과. 수정하지 않음 |
| compactSigner | CompactSigner | 서명 인터페이스 | M | [Link](#21-compactsigner) |
| verificationMethod | String | 서명 키의 DID URL(fragment 포함) | M | "#" 필수. JWS kid로 쓰고 "#" 뒤가 키 ID |
| publicKeyMultibase | String | 서명 키의 Multibase 압축 P-256 공개키 | M | "z"(base58btc) 또는 "m"(base64). jwk 헤더용 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | Compact JWS | M | 헤더는 1.2.1과 같음 |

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
`Authorization Request 파라미터를 PrivateKey로 서명해 RFC9101 Request Object(JWS, ES256)를 만듭니다.`

실패(서명자나 키가 null, "#"가 없는 verificationMethod, 잘못된 공개키, 서명 오류)는 모두 ERR_CODE_AUTH_SIGN_FAILED의 OID4VPException으로 던집니다. authRequest 복사본에 `iat` 클레임(초)을 넣습니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| authRequest | Map\<String, Object\> | Authorization Request 파라미터 | M | buildAuthorizationRequest 결과. 수정하지 않음 |
| privateKey | PrivateKey | 서명용 개인키 | M | EC P-256 키 |
| verificationMethod | String | 서명 키의 DID URL(fragment 포함) | M | "#" 필수. JWS kid로 쓰고 "#" 뒤가 키 ID |
| publicKeyMultibase | String | 서명 키의 Multibase 압축 P-256 공개키 | M | "z"(base58btc) 또는 "m"(base64). jwk 헤더용 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | Compact JWS | M | 헤더는 1.2.2와 같음 |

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
`Authorization Request 파라미터를 alg, typ, x5c 헤더를 가진 JWS(ES256)로 서명합니다.`

privateKey가 null이거나 서명에 실패하면 ERR_CODE_AUTH_SIGN_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| authRequest | Map\<String, Object\> | Authorization Request 파라미터 | M | buildAuthorizationRequest 결과. 수정하지 않음 |
| privateKey | PrivateKey | 리프 인증서의 개인키 | M | EC P-256 키 |
| x5cCertChain | List\<String\> | 인증서 체인(리프 우선, Base64 DER) | M | 검증하지 않음 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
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
`설정된 client ID scheme(clientId.scheme)이 x509_san_dns인지 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | clientId.scheme이 "x509_san_dns"이면 true | M |  |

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
`createdAt 이후 세션 TTL(session.sessionTtl)이 지났는지 확인합니다. 지났으면 상태를 EXPIRED로 바꾸고 expiresAt을 기록해 세션을 저장합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| session | VerificationSession | 검증 세션 | M | createdAt이 null이면 안 됨 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 만료되었으면 true | M | 세션과 저장소를 변경하는 부수 효과 있음 |

### Function Declaration

```java
boolean isSessionExpired(VerificationSession session)
```

### Function Usage
```java
if (authorizationService.isSessionExpired(session)) {
    // 이제 session.getStatus()는 "EXPIRED"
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
`VP Token의 전체 검증을 수행합니다. 서명 검증과 Presentation Binding 검증을 모두 포함합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | String | 검증할 Credential 문자열 | M | |
| verificationConfig | VerificationConfig | 검증 설정 | M | [Link](#33-verificationconfig) |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 검증 성공 여부 | M | |

### Function Declaration

```java
boolean verifyVerifiablePresentation(String credential, VerificationConfig verificationConfig) 
    throws FormatterException
```

### Function Usage
```java
VPTokenVerifier verifier = new SDJWTVPVerifier(); // formatter SDK 구현체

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
`Credential의 암호학적 서명만 검증합니다. Presentation Binding은 검증하지 않습니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | String | Credential 문자열 | M | |
| issuerPublicKey | String | Base64 인코딩된 발급자 압축 공개키 | M | |
| holderPublicKey | String | Base64 인코딩된 보유자 압축 공개키 | O | null 가능 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 서명 유효 여부 | M | |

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
`Credential의 Presentation Binding(aud, nonce)이 예상값과 일치하는지 검증합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | String | Credential 문자열 | M | |
| expectedClientId | String | 예상 Client ID (aud) | M | |
| expectedNonce | String | 예상 Nonce | M | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 바인딩 일치 여부 | M | |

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
`Credential에서 발급자 식별자(kid 또는 x5c)를 추출합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | String | Credential 문자열 | M | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| IdentifierResult | 식별자 타입과 값 | O | null 가능 |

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
`Credential에서 보유자 식별자(cnf.kid 또는 cnf.x5c)를 추출합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | String | Credential 문자열 | M | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| IdentifierResult | 식별자 타입과 값 | O | Key Binding 없으면 null |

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
`Raw Credential 문자열을 ParsedCredential 객체로 파싱합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| rawCredential | String | Raw Credential 문자열 | M | |
| format | String | Credential 포맷 | O | null이면 자동 감지 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| ParsedCredential | 파싱된 Credential | M | [Link](#35-parsedcredential) |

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
`요청된 포맷이 지원되는지 확인합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| requiredFormat | String | 요청 포맷 | O | null이면 true 반환 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 지원 여부 | M | |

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
`Credential이 메타데이터 요구사항(vct_values, doctype 등)과 일치하는지 확인합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | ParsedCredential | 파싱된 Credential | M | |
| metadata | Map\<String, Object\> | 메타데이터 요구사항 | O | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 일치 여부 | M | |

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
`Credential의 발급자가 신뢰할 수 있는 기관 목록과 일치하는지 확인합니다. 포맷별 어댑터에 위임합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | ParsedCredential | 파싱된 Credential | M | |
| trustedAuthorities | List\<DCQLQuery.TrustedAuthority\> | 신뢰 기관 제약 조건 | O | null/empty 시 true 반환 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 일치 여부 | M | |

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
`DCQL 쿼리를 기반으로 Credential에서 매칭되는 클레임 이름을 추출합니다. 포맷별 어댑터에 위임합니다 (JSON 포맷은 path 기반, mdoc은 namespace+claim_name 기반).`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| dcqlQuery | DCQLQuery | DCQL 쿼리 | M | [Link](#34-dcqlquery) |
| credential | ParsedCredential | 파싱된 Credential | M | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Set\<String\> | 매칭된 클레임 이름 집합 | M | mdoc: "namespace.claimName" 형식 |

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
`제출된 Credential ID 집합이 required credential_set의 옵션 중 하나 이상을 충족하는지 검증합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credentialSets | List\<DCQLQuery.CredentialSet\> | DCQL 쿼리의 credential_sets | O | null 시 빈 리스트 반환 |
| presentedCredentialIds | Set\<String\> | 실제 제출된 Credential ID 집합 | M | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| List\<String\> | 오류 메시지 목록; 유효하면 빈 리스트 | M | |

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
`각 DCQL claim query를 포맷 어댑터로 credential과 대조합니다. 어댑터가 비어 있지 않은 매칭 집합을 돌려주면 그 claim query를 만족한 것으로 봅니다. claim_sets는 평가하지 않습니다.`

credential.getFormat()에 등록된 어댑터가 없으면 DCQLException(비검사 예외)을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | ParsedCredential | 파싱된 Credential | M | [Link](#35-parsedcredential) |
| claimQueries | List\<DCQLQuery.ClaimQuery\> | credential query의 claim query 목록 | O | null 또는 빈 목록이면 null 반환 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | 모두 만족하면 null, 아니면 처음 만족하지 못한 claim query 설명 | O | "namespace.claimName", "path=[...]" 또는 "id=..." |

### Function Declaration

```java
static String verifyClaimConstraints(ParsedCredential credential, List<DCQLQuery.ClaimQuery> claimQueries) throws DCQLException
```

### Function Usage
```java
ParsedCredential parsed = DCQLCredentialMatcher.parseCredential(sdJwtCredential, "dc+sd-jwt");
String failed = DCQLCredentialMatcher.verifyClaimConstraints(parsed, credentialQuery.getClaims());
if (failed != null) {
    // claim 제약 불만족: failed
}
```

<br>

## 1.5 OID4VPHelperService

`OID4VPHelperService`는 VP Token 검증 흐름과 다른 서비스가 쓰는 보조 함수를 가진 Spring 빈(`@Component`)입니다. `VPTokenVerifier` 빈(formatter SDK), `SessionRepository`, `VPTokenEncryptor`, `VerifierConfigService`가 필요합니다.

### Constants

| Constant | Value | Description |
|----------|-------|-------------|
| `RESPONSE_MODE_DIRECT_POST` | "direct_post" | 응답 모드 |
| `RESPONSE_MODE_DIRECT_POST_JWT` | "direct_post.jwt" | 암호화 응답 모드 |
| `RESPONSE_MODE_FRAGMENT` | "fragment" | 응답 모드 |
| `RESPONSE_MODE_DC_API` | "dc_api" | Digital Credentials API 응답 모드 |
| `PARAM_STATE` | "state" | 파라미터 이름 |
| `PARAM_ERROR` | "error" | 파라미터 이름 |
| `PARAM_ERROR_DESCRIPTION` | "error_description" | 파라미터 이름 |
| `SESSION_STATUS_CREATED` | "CREATED" | initiateVerification이 세션 생성 |
| `SESSION_STATUS_REQUEST_FETCHED` | "REQUEST_FETCHED" | Wallet이 request_uri 조회 |
| `SESSION_STATUS_COMPLETED` | "COMPLETED" | VP Token 검증 완료 |
| `SESSION_STATUS_FAILED` | "FAILED" | VP Token 검증 실패 |
| `SESSION_STATUS_EXPIRED` | "EXPIRED" | 세션 TTL 초과 |

### 1.5.1 createErrorResponse

### Class Name
`OID4VPHelperService`

### Function Name
`createErrorResponse`

### Function Introduction
`error와 error_description을 가진 OAuth 형식 오류 맵을 만듭니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| errorCode | String | 오류 코드 | M | null 불가 |
| errorDescription | String | 오류 설명 | M | null 불가 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | 불변 맵 {error, error_description} | M | 인자가 null이면 NullPointerException |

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
`파라미터가 null이거나 공백인지 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| param | String | 확인할 값 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | null 또는 공백이면 true | M |  |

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
`dcql_query와 scope가 모두 비었는지 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| dcql_query | String | DCQL 쿼리 JSON | O |  |
| scope | String | Scope | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 둘 다 null 또는 공백이면 true | M |  |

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
`dcql_query와 scope가 모두 주어졌는지 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| dcql_query | String | DCQL 쿼리 JSON | O |  |
| scope | String | Scope | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 둘 다 공백이 아니면 true | M | InitiationService는 이 경우를 거부하지 않고 scope를 우선함 |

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
`응답 모드가 response_uri를 쓰는지(direct_post, direct_post.jwt) 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| responseMode | String | 응답 모드 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | direct_post, direct_post.jwt이면 true | M | dc_api는 false |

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
`주어진 transaction ID를 가진 세션의 state를 찾습니다. 응답에 state가 없는 DC API 흐름에서 사용합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| transactionId | String | 트랜잭션 식별자 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | 세션의 state | O | 세션이 없으면 null |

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
`JSON 문자열을 공백 없이 다시 직렬화합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| jsonString | String | JSON 문자열 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | 압축된 JSON | O | null, 공백, 잘못된 JSON이면 입력을 그대로 반환 |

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
`SecureRandom 16바이트로 state 값을 만들어 패딩 없는 Base64URL(22자, 128비트)로 인코딩합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | State 값 | M |  |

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
`state 값이 22자 이상인지 확인합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| state | String | State 값 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | null, 공백, 22자 미만이면 false | M | handleVPToken은 false여도 경고 로그만 남김 |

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
`값을 UTF-8로 URL 인코딩합니다(application/x-www-form-urlencoded 방식이라 공백은 "+").`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| value | String | 인코딩할 값 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | 인코딩된 값 | O | null 또는 빈 문자열은 그대로 반환 |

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
`vp_token JSON 객체(credential query ID → credential 배열)를 순서 있는 맵으로 파싱합니다. credential은 문자열(SD-JWT, mdoc) 또는 JSON 객체(OpenDID VP)일 수 있습니다.`

입력이 null 또는 공백이면 ERR_CODE_VP_TOKEN_NULL, 올바른 JSON이 아니거나 값이 배열이 아니면 ERR_CODE_VP_TOKEN_PARSE_FAILED의 OID4VPException을 던집니다. 입력 전체를 INFO 로그에 남깁니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| vpTokenJson | String | vp_token JSON 문자열 | M | 모든 값은 배열이어야 함 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, List\<Object\>\> | JSON 순서를 유지하는 LinkedHashMap | M |  |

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
`supports(credential)가 true인 첫 번째 VPTokenVerifier 빈을 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | String | Credential 문자열 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| VPTokenVerifier | 맞는 verifier | O | 없으면 null |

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
`맞는 VPTokenVerifier로 credential에서 발급자 식별자(kid 또는 x5c)를 추출합니다.`

credential이 null 또는 공백이면 ERR_CODE_VP_INVALID_CREDENTIAL, 지원하는 verifier가 없으면 ERR_CODE_VP_NO_VERIFIER_FOUND, verifier가 FormatterException을 던지면 ERR_CODE_VP_TOKEN_PARSE_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | String | Credential 문자열 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| IdentifierResult | 식별자 유형과 값(formatter SDK) | O | null 가능 |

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
`맞는 VPTokenVerifier로 credential에서 보유자 식별자(cnf.kid 또는 cnf.x5c)를 추출합니다.`

credential이 null 또는 공백이면 ERR_CODE_VP_INVALID_CREDENTIAL, 지원하는 verifier가 없으면 ERR_CODE_VP_NO_VERIFIER_FOUND, verifier가 FormatterException을 던지면 ERR_CODE_VP_TOKEN_PARSE_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credential | String | Credential 문자열 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| IdentifierResult | 식별자 유형과 값(formatter SDK) | O | Key Binding이 없으면 null |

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
`VP Token 맵의 모든 credential에서 발급자 식별자를 평탄화 순서로 추출합니다. 결과로 handleVPToken에 넘길 발급자 공개키를 찾습니다.`

credential은 맵 순서, 그다음 목록 순서로 방문하고 문자열이 아닌 credential은 convertToString으로 직렬화합니다. 맵이 null 또는 비어 있으면 ERR_CODE_VP_TOKEN_NULL의 OID4VPException을 던지고, 단건 메서드의 오류도 그대로 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token 맵 (credential query ID → credentials) | M | parseVPToken 결과 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| List\<IdentifierResult\> | 평탄화 순서의 발급자 식별자 | M | 원소는 null 가능 |

### Function Declaration

```java
List<IdentifierResult> extractAllIssuerIdentifiers(Map<String, List<Object>> vpTokenMap) throws OID4VPException
```

### Function Usage
```java
Map<String, List<Object>> vpTokenMap = oid4VPHelperService.parseVPToken(vpTokenJson);
List<IdentifierResult> issuers = oid4VPHelperService.extractAllIssuerIdentifiers(vpTokenMap);
for (IdentifierResult issuer : issuers) {
    // 애플리케이션에서 issuer.getValue()(예: DID URL)로 발급자 공개키를 조회
}
```

<br>

### 1.5.16 extractAllHolderIdentifiers

### Class Name
`OID4VPHelperService`

### Function Name
`extractAllHolderIdentifiers`

### Function Introduction
`VP Token 맵의 모든 credential에서 보유자 식별자를 평탄화 순서로 추출합니다.`

credential은 맵 순서, 그다음 목록 순서로 방문하고 문자열이 아닌 credential은 convertToString으로 직렬화합니다. 맵이 null 또는 비어 있으면 ERR_CODE_VP_TOKEN_NULL의 OID4VPException을 던지고, 단건 메서드의 오류도 그대로 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token 맵 (credential query ID → credentials) | M | parseVPToken 결과 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| List\<IdentifierResult\> | 평탄화 순서의 보유자 식별자 | M | Key Binding이 없는 credential은 null |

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
`문자열 credential은 그대로, 그 밖의 객체(Map 등)는 JSON으로 직렬화해 반환합니다.`

JSON 직렬화에 실패하면 ERR_CODE_VP_INVALID_CREDENTIAL의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| credentialObj | Object | Credential 객체 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | Credential 문자열 | M |  |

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
`DCQLQueryValidator 결과를 valid, success, message, credentialCount를 가진 DCQLResult로 바꿉니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| validationResult | DCQLQueryValidator.ValidationResult | 검증 결과 | M | [Link](#111-dcqlqueryvalidator) |
| dcqlQuery | DCQLQuery | 검증한 DCQL 쿼리 | M | null 불가 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| DCQLResult | 변환 결과 | M | [Link](#37-dcqlresult). data, credentialSetCount는 채우지 않음 |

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
`state로 세션을 찾아 VP Token을 받을 수 있는 상태인지 확인하고 processVPTokenWithDCQL로 VP Token을 검증합니다.`

검증 전에 400 `invalid_session`(state에 해당하는 세션 없음), `session_expired`, `session_already_completed`, `session_already_failed`, `invalid_session_state`(CREATED, REQUEST_FETCHED 외 상태)를 돌려줄 수 있습니다. 예상하지 못한 런타임 오류는 500 `processing_error`입니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token 맵 (credential query ID → credentials) | M | parseVPToken 결과 |
| issuerPublicKeys | List\<String\> | Base64 인코딩된 발급자 압축 공개키 | O | kid 기반 credential마다 하나, 평탄화 순서 |
| holderPublicKeys | List\<String\> | Base64 인코딩된 보유자 압축 공개키 | O | 같은 순서, null 가능 |
| trustedRoots | List\<X509Certificate\> | x5c 기반 credential용 신뢰 루트 인증서 | O | 5인자 오버로드만. 4인자 오버로드는 null 전달 |
| state | String | 응답의 state 파라미터 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| ServiceResult\<Map\<String, Object\>\> | 검증 결과 | M | 1.5.21 참조 |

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
List<String> issuerPublicKeys = ...;      // extractAllIssuerIdentifiers 결과로 조회
List<X509Certificate> trustedRoots = ...; // x5c 기반 credential용, 없으면 null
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
`createdAt 이후 세션 TTL이 지났는지 확인합니다. 지났으면 상태를 EXPIRED로 바꾸고 expiresAt을 기록해 세션을 저장합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| session | VerificationSession | 검증 세션 | M | createdAt이 null이면 안 됨 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 만료되었으면 true | M | AuthorizationService.isSessionExpired와 동작 같음 |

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
`VP Token의 모든 credential을 세션의 DCQL 쿼리로 검증한 뒤 암호화한 VP Token을 저장하고 세션을 완료합니다. 세션 상태와 TTL은 확인하지 않습니다(handleVPToken이 확인).`

1. 맵의 각 credential query ID는 DCQL 쿼리에 있어야 하고(ERR_CODE_VP_DCQL_ID_MISMATCH, ERR_CODE_VP_DCQL_NO_CREDENTIALS), credential이 둘 이상이면 `multiple=true`여야 합니다(ERR_CODE_VP_CREDENTIAL_COUNT_MISMATCH).
2. 각 credential은 지원하는 VPTokenVerifier가 있어야 하고(ERR_CODE_VP_NO_VERIFIER_FOUND), CredentialAdapter가 판별한 포맷이 DCQL 포맷과 같아야 하며(ERR_CODE_VP_FORMAT_MISMATCH), `meta`가 맞아야 합니다(ERR_CODE_VP_META_MISMATCH). claim 제약은 `verification.enforceClaimConstraints`가 true일 때만 확인합니다(ERR_CODE_VP_CLAIM_MISMATCH).
3. kid 기반 credential은 다음 순서의 발급자·보유자 키를 씁니다(목록이 모자라면 ERR_CODE_VP_INSUFFICIENT_KEYS). x5c 기반 credential(SD_JWT_X5C, MSO_MDOC_X5C)은 키를 쓰지 않고, `verification.skipX5cChainValidation`이 true가 아니면 trustedRoots가 필요합니다.
4. Presentation binding(client_id, nonce. dc_api는 생략. mdoc은 응답 URL과, direct_post.jwt이면 client_metadata.jwks 첫 EC 키의 JWK thumbprint도 바인딩)과 서명을 검증합니다(ERR_CODE_VP_VERIFICATION_FAILED).
5. DCQL 쿼리의 모든 credential query가 있어야 하고(ERR_CODE_VP_CREDENTIAL_COUNT_MISMATCH), credential_sets를 만족해야 하며(ERR_CODE_VP_CREDENTIAL_SET_NOT_SATISFIED), trusted_authorities가 맞아야 합니다(ERR_CODE_VP_TRUSTED_AUTHORITY_MISMATCH).
6. 성공하면 VP Token JSON을 VPTokenEncryptor로 암호화해 `session.vpToken`에 넣고 상태를 COMPLETED로 바꿔 저장합니다. 실패하면 상태를 FAILED로 바꾸고 400 `vp_processing_error`(예상하지 못한 런타임 오류는 500)를 오류 메시지와 함께 돌려줍니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| vpTokenMap | Map\<String, List\<Object\>\> | VP Token 맵 (credential query ID → credentials) | M | parseVPToken 결과 |
| issuerPublicKeys | List\<String\> | Base64 인코딩된 발급자 압축 공개키 | O | kid 기반 credential만 순서대로 사용 |
| holderPublicKeys | List\<String\> | Base64 인코딩된 보유자 압축 공개키 | O | issuerPublicKeys와 같은 인덱스, null 가능 |
| trustedRoots | List\<X509Certificate\> | x5c 기반 credential용 신뢰 루트 인증서 | O | 5인자 오버로드만 |
| session | VerificationSession | 검증 세션 | M | [Link](#32-verificationsession) |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| ServiceResult\<Map\<String, Object\>\> | 검증 결과 | M | 성공: client_metadata에 callback_url이 있으면 {redirect_uri}, 없으면 빈 맵 |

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
`DCQL 쿼리 JSON 문자열을 DCQLQuery 객체로 파싱합니다.`

JSON이 잘못되면 ERR_CODE_DCQL_PARSE_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| dcqlQueryJson | String | DCQL 쿼리 JSON | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| DCQLQuery | 파싱된 DCQL 쿼리 | O | 입력이 null 또는 공백이면 null |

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
`vp_token의 키(credential query ID)가 DCQL 쿼리에 정의되어 있는지 확인합니다.`

쿼리에 credentials가 없으면 ERR_CODE_VP_DCQL_NO_CREDENTIALS, ID가 정의되지 않았으면 ERR_CODE_VP_DCQL_ID_MISMATCH의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| dcqlQuery | DCQLQuery | DCQL 쿼리 | O | null이면 확인하지 않음 |
| credentialType | String | vp_token의 credential query ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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

OAuth scope 값을 DCQL 쿼리로 매핑하는 Spring 빈입니다. 활성 매핑을 `DCQLScopeMappingRepository`에서 읽어 메모리 캐시에 두며 `scopeToDCQL`은 캐시만 읽습니다. CRUD 메서드(1.6.11~1.6.17)는 관리 API용입니다.

### 1.6.1 init

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`init`

### Function Introduction
`활성 scope 매핑을 캐시에 적재합니다. 빈 생성 시 Spring이 한 번 호출합니다(@PostConstruct).`

JSON을 파싱할 수 없거나 credential ID나 claim ID가 중복된 매핑은 오류 로그를 남기고 건너뜁니다. 저장소가 RuntimeException을 던지면 OID4VPException(ERR_CODE_SCOPE_LOAD_FAILED)을 감싼 RuntimeException을 던져 빈 생성이 실패합니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

### Function Declaration

```java
void init()
```

### Function Usage
```java
// Spring이 호출합니다. 나중에 다시 읽으려면 reloadMappings()를 사용합니다.
```

<br>

### 1.6.2 getScopeMappings

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`getScopeMappings`

### Function Introduction
`캐시된 scope → DCQL 쿼리 매핑을 반환합니다. 캐시가 비어 있으면 저장소에서 다시 읽습니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, DCQLQuery\> | 활성 매핑(scope → 쿼리) | M | 캐시 객체 자체이므로 수정하지 말 것 |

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
`저장소에서 활성 매핑을 다시 읽어 캐시에 넣습니다.`

저장소 오류 시 init과 같은 RuntimeException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

### Function Declaration

```java
void reloadMappings()
```

### Function Usage
```java
scopeToDCQLMapperService.reloadMappings(); // 저장소를 직접 바꾼 뒤
```

<br>

### 1.6.4 clearCache

### Class Name
`ScopeToDCQLMapperService`

### Function Name
`clearCache`

### Function Introduction
`캐시를 비웁니다. scopeToDCQL은 스스로 다시 읽지 않으므로 reloadMappings나 getScopeMappings를 호출하기 전까지 scope 조회가 실패합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`공백으로 구분된 scope 문자열을 캐시로 DCQL 쿼리로 바꿉니다. 모르는 scope 값은 무시하고 여러 개가 맞으면 mergeDCQLQueries로 병합합니다.`

병합할 쿼리끼리 ID가 겹치면 OID4VPException(ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID, ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID)을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| scope | String | Scope 문자열 (예: "pid mdl") | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| DCQLQuery | DCQL 쿼리 | O | scope가 비었거나 매핑된 값이 없으면 null |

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
`scope로 찾은 매핑을 추가하거나 갱신하고 쿼리를 캐시에 넣습니다.`

새 매핑은 enabled=true로 저장하고 기존 매핑은 enabled 값을 유지하지만, 비활성 매핑이라도 쿼리를 캐시에 넣습니다. ID가 중복되면 ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID나 ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID, 직렬화에 실패하면 ERR_CODE_SCOPE_SAVE_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| scope | String | Scope 값 | M |  |
| dcqlQuery | DCQLQuery | DCQL 쿼리 | M | credential ID와 claim ID 중복 불가 |
| description | String | 설명 | O | 3인자 오버로드만. 2인자 오버로드는 null을 넣어 기존 설명을 덮어씀 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`scope의 매핑을 저장소와 캐시에서 삭제합니다.`

저장소 오류는 OID4VPException(ERR_CODE_SCOPE_DELETE_FAILED)을 감싼 RuntimeException으로 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| scope | String | Scope 값 | M | 없어도 오류 아님 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`scope 매핑을 활성 또는 비활성으로 바꾸고 캐시를 갱신합니다.`

OID4VPException을 감싼 RuntimeException을 던집니다: scope가 없으면 ERR_CODE_SCOPE_NOT_FOUND, 저장된 쿼리를 파싱할 수 없으면 ERR_CODE_SCOPE_UPDATE_FAILED.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| scope | String | Scope 값 | M | 존재해야 함 |
| enabled | boolean | true면 활성 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`여러 DCQL 쿼리를 하나로 병합합니다. credentials와 credential_sets를 순서대로 이어 붙이고 transaction_data는 버립니다.`

ID가 둘 이상의 쿼리에 나오면 ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID나 ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| queries | List\<DCQLQuery\> | 병합할 쿼리 목록 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| DCQLQuery | 병합된 쿼리 | M |  |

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
`credential ID가 유일한지, claim ID가 쿼리 전체에서(credential 안에서만이 아니라) 유일한지 확인합니다. 모르는 claim ID를 참조하는 claim_sets는 로그만 남깁니다.`

ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID나 ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| query | DCQLQuery | DCQL 쿼리 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`저장소의 모든 매핑(비활성 포함)을 맵으로 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| List\<Map\<String, Object\>\> | 매핑 목록 | M | dcqlQuery는 파싱된 객체 또는 원문 문자열과 dcqlQueryParseError. createdAt, updatedAt은 ISO 문자열 |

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
`ID로 매핑 하나를 맵으로 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| id | Long | 매핑 ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | 매핑 맵: id, scope, dcqlQuery, description, enabled, createdAt, updatedAt | O | 없으면 null |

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
`새 활성 매핑을 만들고 캐시를 다시 읽습니다.`

ERR_CODE_SCOPE_ALREADY_EXISTS, ERR_CODE_DCQL_PARSE_FAILED, ERR_CODE_SCOPE_DUPLICATE_CREDENTIAL_ID, ERR_CODE_SCOPE_DUPLICATE_CLAIM_ID의 OID4VPException을 던집니다. DCQLQueryValidator 검증은 하지 않습니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| scope | String | Scope 값 | M | 아직 없어야 함 |
| dcqlJson | String | DCQL 쿼리 JSON | M | 그대로 저장 |
| description | String | 설명 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | 생성한 매핑 | M | 키는 1.6.11과 같음 |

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
`매핑에서 주어진 필드만 고치고 캐시를 다시 읽습니다. null이나 공백 값은 바꾸지 않습니다(description은 null일 때만).`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| id | Long | 매핑 ID | M |  |
| scope | String | 새 scope 값 | O | 다른 매핑이 쓰면 ERR_CODE_SCOPE_ALREADY_EXISTS |
| dcqlJson | String | 새 DCQL 쿼리 JSON | O | 파싱과 ID 중복 확인 |
| description | String | 새 설명 | O |  |
| enabled | Boolean | 새 활성 여부 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | 수정한 매핑 | O | ID가 없으면 null |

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
`ID로 매핑을 삭제하고 캐시를 다시 읽습니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| id | Long | 매핑 ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 삭제했으면 true, ID가 없으면 false | M |  |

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
`매핑의 활성 여부를 뒤집고 캐시를 다시 읽습니다.`

런타임 오류(enabled 값이 null인 경우 포함)는 ERR_CODE_SCOPE_UPDATE_FAILED의 OID4VPException으로 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| id | Long | 매핑 ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | 수정한 매핑 | O | ID가 없으면 null |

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
`DCQL 쿼리 JSON을 저장하지 않고 파싱해 ID 중복을 확인합니다. 오류는 던지지 않고 맵으로 돌려줍니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| dcqlJson | String | DCQL 쿼리 JSON | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | {valid: true, parsedQuery, warnings?} 또는 {valid: false, error} | M | credentials가 없으면 warnings에 "credentials array is empty" |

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

`OID4VPRepository`에 type `OID4VP`로 저장된 `OID4VPConfig`를 읽어 캐시하는 Spring 빈입니다. 다른 서비스는 모두 `getOID4VPConfig`로 설정을 읽습니다.

### 1.7.1 init

### Class Name
`VerifierConfigService`

### Function Name
`init`

### Function Introduction
`설정을 캐시에 적재합니다. Spring이 한 번 호출하며(@PostConstruct), 설정이 없거나 잘못되면 애플리케이션이 시작하지 못합니다.`

OID4VPException을 감싼 RuntimeException을 던집니다: type OID4VP 레코드가 없으면 ERR_CODE_CONFIG_NOT_FOUND, JSON을 파싱할 수 없으면 ERR_CODE_CONFIG_LOAD_FAILED.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

### Function Declaration

```java
void init()
```

### Function Usage
```java
// Spring이 호출합니다. OID4VPRepository에 type "OID4VP" 레코드가 미리 있어야 합니다.
```

<br>

### 1.7.2 getOID4VPConfig

### Class Name
`VerifierConfigService`

### Function Name
`getOID4VPConfig`

### Function Introduction
`캐시된 설정을 반환하고, 캐시가 비어 있으면 저장소에서 읽습니다.`

OID4VPException을 감싼 RuntimeException을 던집니다: type OID4VP 레코드가 없으면 ERR_CODE_CONFIG_NOT_FOUND, JSON을 파싱할 수 없으면 ERR_CODE_CONFIG_LOAD_FAILED.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| OID4VPConfig | Verifier 설정 | M | [Link](#36-oid4vpconfig). 공유 캐시 객체 |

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
`저장소에서 설정을 다시 읽어 캐시에 넣고 반환합니다.`

OID4VPException을 감싼 RuntimeException을 던집니다: type OID4VP 레코드가 없으면 ERR_CODE_CONFIG_NOT_FOUND, JSON을 파싱할 수 없으면 ERR_CODE_CONFIG_LOAD_FAILED.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| OID4VPConfig | 다시 읽은 설정 | M |  |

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
`캐시를 비워 다음 getOID4VPConfig 호출 때 설정을 다시 읽게 합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`설정을 JSON으로 직렬화해 type OID4VP 레코드를 추가하거나 갱신하고 캐시를 바꿉니다.`

직렬화에 실패하면 OID4VPException(ERR_CODE_CONFIG_SAVE_FAILED)을 감싼 RuntimeException을 던집니다. VPTokenEncryptor는 생성될 때만 crypto.vpTokenEncryptionKey를 읽으므로 키 변경은 재시작 후 반영됩니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| config | OID4VPConfig | 저장할 설정 | M | [Link](#36-oid4vpconfig) |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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

`OID4VPRepository`의 설정 레코드(`OID4VPConfigDto`)를 관리하는 Spring 빈입니다. type `OID4VP` 레코드를 만들거나 고치면 `VerifierConfigService` 캐시를 다시 읽습니다.

### 1.8.1 getAllConfigs

### Class Name
`ConfigService`

### Function Name
`getAllConfigs`

### Function Introduction
`모든 설정 레코드를 맵으로 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| List\<Map\<String, Object\>\> | 레코드 목록 | M | config는 파싱된 객체 또는 원문 문자열과 configParseError |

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
`ID로 설정 레코드 하나를 맵으로 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| id | Long | 레코드 ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | 레코드 맵: id, type, config, createdAt, updatedAt | O | 없으면 null |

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
`type이 쓰이지 않았고 JSON이 OID4VPConfig로 파싱되는지 확인한 뒤 설정 레코드를 만듭니다.`

ERR_CODE_CONFIG_ALREADY_EXISTS나 ERR_CODE_CONFIG_LOAD_FAILED(잘못된 JSON)의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| type | String | 레코드 유형 | M | SDK는 "OID4VP"만 읽음 |
| configJson | String | OID4VPConfig JSON | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | 생성한 레코드 | M |  |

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
`레코드의 type이나 JSON을 고칩니다. null이나 공백 값은 바꾸지 않습니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| id | Long | 레코드 ID | M |  |
| type | String | 새 유형 | O | 다른 레코드가 쓰면 ERR_CODE_CONFIG_ALREADY_EXISTS |
| configJson | String | 새 OID4VPConfig JSON | O | 잘못되면 ERR_CODE_CONFIG_LOAD_FAILED |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | 수정한 레코드 | O | ID가 없으면 null |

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
`ID로 설정 레코드를 삭제합니다. VerifierConfigService 캐시는 비우지 않습니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| id | Long | 레코드 ID | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 삭제했으면 true, ID가 없으면 false | M |  |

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
`설정 JSON을 저장하지 않고 파싱해 빠진 기본 필드를 경고로 알려 줍니다. 오류는 던지지 않고 맵으로 돌려줍니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| configJson | String | OID4VPConfig JSON | M | null 불가 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | {valid: true, parsedConfig, warnings?} 또는 {valid: false, error} | M | baseUrl, clientName, clientId.scheme, clientId.value가 비면 경고 |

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
`JSON 문자열이 OID4VPConfig로 파싱되는지 확인합니다.`

파싱에 실패하면 ERR_CODE_CONFIG_LOAD_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| configJson | String | OID4VPConfig JSON | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`설정으로 기본 클라이언트 메타데이터(client_name, vp_formats_supported)를 만듭니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| ClientMetadata | 기본 클라이언트 메타데이터 | M | [Link](#310-clientmetadata) |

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
`설정의 clientMetadata.vpFormatsSupported를 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | 지원 VP 포맷 | M | 기본값은 빈 맵 |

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

이용 기관 애플리케이션이 transaction ID로 세션 결과를 읽는 Spring 빈입니다. 반환하는 VP Token에는 개인정보를 포함한 원본 credential이 들어 있습니다.

### 1.10.1 getDecryptedVPToken

### Class Name
`SPHelperService`

### Function Name
`getDecryptedVPToken`

### Function Introduction
`COMPLETED 세션에 저장된 VP Token을 복호화해 반환합니다.`

ERR_CODE_GENERAL_NULL_PARAMETER(빈 ID), ERR_CODE_AUTH_INVALID_SESSION(세션 없음), ERR_CODE_AUTH_SESSION_NOT_COMPLETED(상태가 COMPLETED가 아님), ERR_CODE_VP_TOKEN_NULL(저장된 VP Token 없음), ERR_CODE_CRYPTO_DECRYPT_FAILED, ERR_CODE_VP_TOKEN_PARSE_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| transactionId | String | initiateVerification이 돌려준 트랜잭션 식별자 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | {transactionId, status, vpToken, nonce, createdAt, updatedAt} | M | vpToken은 credential query ID → credentials 맵 |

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
`저장된 VP Token을 복호화하고 세션 DCQL 쿼리에서 요청한 포맷의 CredentialAdapter로 각 credential을 파싱합니다.`

ERR_CODE_GENERAL_NULL_PARAMETER(빈 ID), ERR_CODE_AUTH_INVALID_SESSION(세션 없음), ERR_CODE_AUTH_SESSION_NOT_COMPLETED(상태가 COMPLETED가 아님), ERR_CODE_VP_TOKEN_NULL(저장된 VP Token 없음), ERR_CODE_CRYPTO_DECRYPT_FAILED, ERR_CODE_VP_TOKEN_PARSE_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| transactionId | String | initiateVerification이 돌려준 트랜잭션 식별자 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Map\<String, Object\> | {transactionId, status, credentials, nonce, createdAt} | M | 각 credential: {id, format, claims, metadata}, 파싱 실패 시 {id, format, parseError} |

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
`세션 상태를 반환합니다. TTL을 평가하지 않으므로 만료된 세션도 TTL 확인이 실행되기 전까지 이전 상태를 유지합니다.`

ERR_CODE_GENERAL_NULL_PARAMETER(빈 ID)나 ERR_CODE_AUTH_INVALID_SESSION(세션 없음)의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| transactionId | String | initiateVerification이 돌려준 트랜잭션 식별자 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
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
`DCQL 쿼리 구조를 검증해 오류와 경고를 모읍니다. 예외를 던지지 않습니다.`

- 오류: credentials 없음 또는 빈 배열, credential id나 format 없음, 영문자·숫자·"_"·"-" 외 문자가 있는 id, credential ID 중복, credential 안의 claim ID 중복, path 없음(mso_mdoc, mso_mdoc-did는 namespace + claim_name 또는 path), 빈 문자열·정수·null 외의 path 원소, 잘못된 claim_sets나 credential_sets 참조, type이나 values가 없는 trusted_authorities, 배열이 아닌 meta.vct_values, 문자열이 아닌 meta.doctype_value.
- 경고: 등록된 어댑터가 지원하지 않고 jwt_vc_json, jwt_vc, ldp_vc, mso_mdoc, mso_mdoc-did도 아닌 format, 빈 values, 값 유형 혼합, 빈 trusted_authorities, 모르는 trusted authority 유형, 빈 meta.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| dcqlQuery | DCQLQuery | DCQL 쿼리 | O | null이면 오류 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| DCQLQueryValidator.ValidationResult | 검증 결과 | M | 아래 표 참조 |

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

`DCQLQueryValidator.ValidationResult`는 public static 중첩 클래스입니다.

| Method | Return Type | Description |
|--------|-------------|-------------|
| `addError(String error)` | void | 오류 추가 |
| `addWarning(String warning)` | void | 경고 추가 |
| `getErrors()` | List\<String\> | 수정 불가 오류 목록 |
| `getWarnings()` | List\<String\> | 수정 불가 경고 목록 |
| `isValid()` | boolean | 오류가 없으면 true |
| `hasErrors()` | boolean | 오류가 있으면 true |
| `hasWarnings()` | boolean | 경고가 있으면 true |
| `getSummary()` | String | "Validation: N errors, M warnings" |

<br>

## 1.12 CredentialAdapterRegistry

`DCQLCredentialMatcher`와 `DCQLQueryValidator`가 쓰는 `CredentialAdapter` 싱글턴 레지스트리입니다. `SDJWTCredentialAdapter`, `OpenDIDVCCredentialAdapter`, `MDocCredentialAdapter` 순서로 등록된 상태로 생성됩니다.

### 1.12.1 getInstance

### Class Name
`CredentialAdapterRegistry`

### Function Name
`getInstance`

### Function Introduction
`싱글턴 레지스트리를 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| CredentialAdapterRegistry | 레지스트리 | M |  |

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
`어댑터를 뒤에 추가합니다. 조회는 포맷을 지원하는 첫 어댑터를 돌려주므로 추가한 어댑터가 같은 포맷의 기본 어댑터를 대신할 수 없습니다.`

어댑터 목록은 동기화되지 않으므로 요청 처리 전, 시작 시점에 등록합니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| adapter | CredentialAdapter | 등록할 어댑터 | O | [Link](#23-credentialadapter). null은 무시 |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

### Function Declaration

```java
void registerAdapter(CredentialAdapter adapter)
```

### Function Usage
```java
CredentialAdapterRegistry registry = CredentialAdapterRegistry.getInstance();
registry.registerAdapter(new MyCredentialAdapter()); // 시작 시 한 번 등록
```

<br>

### 1.12.3 findAdapter

### Class Name
`CredentialAdapterRegistry`

### Function Name
`findAdapter`

### Function Introduction
`supports(format)가 true인 첫 어댑터를 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| format | String | Credential 포맷 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Optional\<CredentialAdapter\> | 맞는 어댑터 | M | 없으면 빈 Optional |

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
`포맷을 모를 때 원본 credential 내용으로 어댑터를 추정합니다.`

판별 순서: "~"가 있으면 dc+sd-jwt 어댑터, "@context"와 "VerifiablePresentation"이 있으면 opendid_vc 어댑터, Base64나 Base64URL CBOR DeviceResponse이면 mso_mdoc 어댑터.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| rawCredential | String | 원본 credential | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Optional\<CredentialAdapter\> | 추정한 어댑터 | M | null, 공백, 판별 불가면 빈 Optional |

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
`등록된 모든 어댑터가 지원하는 포맷을 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| Set\<String\> | 수정 불가 포맷 집합 | M | 기본: vc+sd-jwt, dc+sd-jwt, dc+sd-jwt-did, opendid_vc, mso_mdoc, mso_mdoc-did |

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
`등록된 어댑터 중 그 포맷을 지원하는 것이 있는지 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| format | String | Credential 포맷 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| boolean | 지원하면 true | M |  |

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
`등록된 어댑터를 조회 순서대로 반환합니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| List\<CredentialAdapter\> | 수정 불가 목록 | M |  |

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

검증한 VP Token을 세션에 저장하기 전에 `crypto.vpTokenEncryptionKey`로 AES-256-GCM 암호화하는 Spring 빈(`@Component`)입니다.

### 1.13.1 VPTokenEncryptor

### Class Name
`VPTokenEncryptor`

### Function Name
`VPTokenEncryptor`

### Function Introduction
`crypto.vpTokenEncryptionKey(Base64, 32바이트)에서 한 번 읽은 키로 암호화기를 만듭니다.`

키가 없으면 ERR_CODE_CRYPTO_KEY_NOT_CONFIGURED, 32바이트가 아니면 ERR_CODE_CRYPTO_INVALID_KEY_LENGTH의 OID4VPException을 감싼 RuntimeException을, Base64가 아니면 IllegalArgumentException을 던집니다. 빈이므로 애플리케이션이 시작하지 못합니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| configService | VerifierConfigService | 설정 서비스 | M | [Link](#17-verifierconfigservice) |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| VPTokenEncryptor | 생성된 인스턴스 | M |  |

### Function Declaration

```java
VPTokenEncryptor(VerifierConfigService configService)
```

### Function Usage
```java
VPTokenEncryptor encryptor = new VPTokenEncryptor(verifierConfigService); // 보통 Spring이 주입
```

<br>

### 1.13.2 encrypt

### Class Name
`VPTokenEncryptor`

### Function Name
`encrypt`

### Function Introduction
`무작위 12바이트 IV로 텍스트를 AES-256-GCM 암호화합니다.`

실패하면 OID4VPException(ERR_CODE_CRYPTO_ENCRYPT_FAILED)을 감싼 RuntimeException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| plainText | String | 암호화할 텍스트 | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | Base64(IV + 암호문 + 태그) | O | 입력이 null 또는 빈 문자열이면 null |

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
`encrypt가 만든 값을 복호화합니다.`

Base64 오류, 다른 키, 변조된 값은 OID4VPException(ERR_CODE_CRYPTO_DECRYPT_FAILED)을 감싼 RuntimeException으로 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| encryptedBase64 | String | Base64(IV + 암호문 + 태그) | O |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | 평문 | O | 입력이 null 또는 빈 문자열이면 null |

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
`crypto.vpTokenEncryptionKey로 쓸 무작위 32바이트 키를 Base64로 만듭니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| String | Base64 인코딩된 32바이트 키 | M |  |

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

JWE로 전송된 Authorization Response(`direct_post.jwt`)를 복호화하는 Spring 빈(`@Component`)입니다. `encryption` 설정과 관계없이 `alg=ECDH-ES`, `enc=A256GCM`만 허용합니다. 수신자 개인키는 애플리케이션이 관리합니다.

### 1.14.1 parseHeader

### Class Name
`JweResponseDecryptor`

### Function Name
`parseHeader`

### Function Introduction
`복호화하지 않고 JWE 보호 헤더를 읽습니다. kid로 개인키를 고를 때 사용합니다.`

입력이 null이거나 JWE가 아니면 ERR_CODE_CRYPTO_JWE_HEADER_PARSE_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| jweCompact | String | Compact JWE(response 파라미터) | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| JWEHeader | 보호 헤더(Nimbus JOSE) | M |  |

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
`수신자 EC 개인키로 Compact JWE를 복호화합니다.`

인자가 null이거나 다른 alg/enc, 파싱 오류, 복호화 실패이면 ERR_CODE_CRYPTO_JWE_DECRYPT_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| jweCompact | String | Compact JWE | M |  |
| recipientPrivateKey | ECPrivateKey | client_metadata.jwks로 알린 공개키의 개인키 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| JweResponseDecryptor.DecryptedResponse | 평문과 보호 헤더 | M | 아래 표 참조 |

### Function Declaration

```java
JweResponseDecryptor.DecryptedResponse decrypt(String jweCompact, ECPrivateKey recipientPrivateKey) throws OID4VPException
```

### Function Usage
```java
ECPrivateKey responseKey = ...; // parseHeader(responseJwe).getKeyID()로 고른 키
JweResponseDecryptor.DecryptedResponse decrypted = jweResponseDecryptor.decrypt(responseJwe, responseKey);
String payload = decrypted.getPlaintext(); // vp_token과 state가 든 JSON
```

<br>

### DecryptedResponse

`JweResponseDecryptor.DecryptedResponse`는 `DecryptedResponse(String plaintext, JWEHeader protectedHeader)`로 만드는 public static 중첩 클래스입니다.

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getPlaintext()` | String | 복호화한 페이로드(direct_post.jwt이면 응답 파라미터 JSON 객체) |
| `getProtectedHeader()` | JWEHeader | JWE 보호 헤더 |

<br>

## 1.15 SignedJWT

`AuthorizationService`가 쓰는 간단한 JWS 생성기입니다. 헤더와 페이로드 맵을 Jackson으로 직렬화해 `JWSSigner`로 서명합니다.

### 1.15.1 SignedJWT

### Class Name
`SignedJWT`

### Function Name
`SignedJWT`

### Function Introduction
`헤더 맵과 페이로드 맵으로 서명 전 JWT를 만듭니다. 맵은 복사하지 않고 검증하지 않습니다.`

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| header | Map\<String, Object\> | JWS 헤더 | M | alg는 서명자와 맞아야 함 |
| payload | Map\<String, Object\> | JWT 클레임 | M |  |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| SignedJWT | 생성된 인스턴스 | M |  |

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
`base64url(header).base64url(payload)를 서명자로 서명하고 서명을 보관합니다.`

JSON 직렬화에 실패하면 ERR_CODE_JWS_SERIALIZE_FAILED의 OID4VPException을 던지고, 서명자 오류는 그대로 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| signer | JWSSigner | 서명자 | M | [Link](#24-jwssigner) |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
| void | 반환값 없음 | - |  |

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
`Compact JWS를 반환합니다. 헤더와 페이로드를 다시 직렬화하므로 sign 이후 맵을 바꾸면 안 됩니다.`

sign을 호출하지 않았으면 ERR_CODE_JWS_NOT_SIGNED, 직렬화에 실패하면 ERR_CODE_JWS_SERIALIZE_FAILED의 OID4VPException을 던집니다.

### Input Parameters

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| - | - | 파라미터 없음 | - | |

### Output Parameters

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|---------|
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

`OID4VPRepositoryAutoConfiguration`은 애플리케이션이 저장소를 제공하지 않을 때 인메모리 저장소를 등록합니다. 일반 `@Configuration` 클래스이며 SDK jar의 `AutoConfiguration.imports`에 들어 있지 않으므로, 컴포넌트 스캔이 `org.omnione.did.oid4vc.oid4vp.config`를 포함하거나(예: `@ComponentScan("org.omnione.did")`) `@Import`로 가져올 때만 적용됩니다.

### Registered Beans

| Bean Method | Condition | Registered Bean |
|-------------|-----------|-----------------|
| `inMemoryOID4VPRepository()` | `@ConditionalOnMissingBean(OID4VPRepository.class)` | `InMemoryOID4VPRepository` ([Link](#25-oid4vprepository)) |
| `inMemorySessionRepository()` | `@ConditionalOnMissingBean(SessionRepository.class)` | `InMemorySessionRepository` ([Link](#22-sessionrepository)) |
| `inMemoryDCQLScopeMappingRepository()` | `@ConditionalOnMissingBean(DCQLScopeMappingRepository.class)` | `InMemoryDCQLScopeMappingRepository` ([Link](#26-dcqlscopemappingrepository)) |

- 각 빈 메서드는 기본 구현을 등록할 때 "No ... bean found. Using InMemory... as default." 로그를 남깁니다.
- 실제 자동 설정이 아니므로 `@ConditionalOnMissingBean`은 이 클래스가 처리되기 전에 등록된 빈만 봅니다. 직접 만든 저장소 빈은 먼저 스캔되는 패키지에 두고(예: `@ComponentScan`에서 `org.omnione.did`보다 앞에 자기 패키지를 적음) 시작 로그를 확인합니다.
- `InMemoryOID4VPRepository`는 빈 상태로 시작하는데 `VerifierConfigService`는 시작 시 type `OID4VP` 레코드가 필요합니다. 설정을 미리 담은 `OID4VPRepository` 빈을 직접 제공합니다(2.5 참조).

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
`미리 계산한 SHA-256 해시에 서명하는 함수형 인터페이스입니다. SDK가 직접 접근할 수 없는 키(HSM, 지갑 등)로 Authorization Request에 서명할 때 ECDSASigner가 사용합니다.`

- `keyId`는 ECDSASigner에 준 키 ID이고(AuthorizationService는 verificationMethod의 "#" 뒤 부분을 넘김), `hash`는 JWS 서명 입력(base64url(header).base64url(payload))의 SHA-256 다이제스트입니다. 다시 해시하지 않습니다.
- 반환값은 아래 표의 형식 중 하나여야 하며, 그 밖의 값은 ERR_CODE_JWS_INVALID_FORMAT으로 거부합니다. sign이 던진 예외는 ERR_CODE_JWS_SIGN_FAILED가 됩니다. AuthorizationService는 둘 다 ERR_CODE_AUTH_SIGN_FAILED로 알립니다.

### Accepted Return Values

| Return Value | Handling |
|--------------|----------|
| 64바이트(r, s, IEEE P1363) | 그대로 사용 |
| DER 인코딩 ECDSA 서명(첫 바이트 0x30) | 64바이트 P1363으로 변환 |
| 첫 바이트가 0x1f 또는 0x20인 65바이트(복구 바이트가 있는 compact 서명) | 첫 바이트 제거 |

### Usage
```java
PrivateKey privateKey = ...; // 애플리케이션이 관리하는 P-256 개인키
CompactSigner signer = (keyId, hash) -> {
    Signature sig = Signature.getInstance("NONEwithECDSA"); // hash는 이미 SHA-256
    sig.initSign(privateKey);
    sig.update(hash);
    return sig.sign(); // DER, SDK가 변환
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
`검증 세션 저장소 인터페이스입니다. 기본 InMemory 구현체가 제공되며, 커스텀 구현(Redis, DB 등)이 가능합니다.`

### Method Contract

| Method | Contract | SDK Caller |
|--------|----------|------------|
| `findByState(String state)` | 없으면(null 포함) Optional.empty() 반환, 예외 없음 | OID4VPHelperService.handleVPToken |
| `findByRequestId(String requestId)` | 없으면(null 포함) Optional.empty() 반환, 예외 없음 | AuthorizationService.getAuthorizationRequest |
| `findByTransactionId(String transactionId)` | 없으면(null 포함) Optional.empty() 반환, 예외 없음 | OID4VPHelperService.resolveStateByTransactionId, SPHelperService |
| `findAll()` | state를 키로 한 모든 세션 | SDK가 호출하지 않음 |
| `saveByState(String state, VerificationSession session)` | state 기준 추가 또는 갱신. 이후 state, requestId, transactionId로 같은 세션을 찾을 수 있어야 함. 모든 필드 저장 | InitiationService.initiateVerification(생성), AuthorizationService.getAuthorizationRequest(REQUEST_FETCHED), isSessionExpired(EXPIRED), OID4VPHelperService.processVPTokenWithDCQL(COMPLETED, FAILED) |
| `existsByState(String state)` | state에 해당하는 세션이 있으면 true | SDK가 호출하지 않음 |
| `clear()` | 모든 세션 삭제 | SDK가 호출하지 않음 |
| `count()` | 세션 수 | SDK가 호출하지 않음 |

- 인터페이스에 삭제 메서드가 없고 SDK는 세션을 지우지 않습니다. 만료되거나 끝난 세션은 애플리케이션에서 삭제합니다(예: Redis TTL, 주기 작업).
- `InMemorySessionRepository`는 `SessionRepository`를 구현하며(이 절 참조), 다른 빈이 없을 때 `OID4VPRepositoryAutoConfiguration`이 등록합니다. 세션을 JVM 메모리의 `ConcurrentHashMap` 3개(state, requestId, transactionId 기준)에 두므로 재시작하면 사라지고, 인스턴스 사이에 공유되지 않으며, 지워지지 않습니다. null 키는 NullPointerException을 던집니다. 개발과 단일 인스턴스 테스트에 적합합니다.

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
`다양한 Credential 포맷(SD-JWT, mDoc, OpenDID VC 등)을 처리하기 위한 어댑터 인터페이스입니다. 각 어댑터는 포맷별 클레임 매칭 및 신뢰 기관 검증 로직을 구현합니다.`

다른 포맷을 지원하려면 이 인터페이스를 구현해 `CredentialAdapterRegistry.getInstance().registerAdapter(...)`로 등록합니다(1.12 참조).

### Method Contract

| Method | Contract |
|--------|----------|
| `getSupportedFormats()` | 어댑터가 처리하는 포맷 식별자 |
| `supports(String format)` | 지원 포맷이면 true, null이면 false |
| `parse(String rawCredential)` | 내용으로 판별한 format을 가진 ParsedCredential 반환. null, 공백, 파싱 불가면 DCQLException |
| `matchesMetadata(ParsedCredential credential, Map<String, Object> metadata)` | DCQL meta 확인. metadata가 null 또는 비면 true |
| `extractAllClaims(ParsedCredential credential)` | 모든 클레임 반환(기본 어댑터는 credential.getAllClaims()). SDK가 호출하지 않음 |
| `getReservedClaimNames()` | 사용자 클레임이 아닌 메타데이터로 보는 클레임 이름. SDK가 호출하지 않음 |
| `extractMatchingClaims(ParsedCredential credential, List<DCQLQuery.ClaimQuery> claimQueries)` | claim query를 만족하는 클레임 이름. claimQueries가 null 또는 비면 모든 클레임 이름. 질의 하나에 대해 비어 있지 않으면 만족 |
| `matchesTrustedAuthorities(ParsedCredential credential, List<DCQLQuery.TrustedAuthority> trustedAuthorities)` | trustedAuthorities가 null 또는 비었거나 하나라도 발급자와 맞으면 true |

### Implementations

`SDJWTCredentialAdapter`, `OpenDIDVCCredentialAdapter`, `MDocCredentialAdapter`는 `CredentialAdapter`를 구현하며(이 절 참조), 각각 public 기본 생성자만 있고 추가 공개 메서드는 없습니다. `CredentialAdapterRegistry`에 기본으로 등록됩니다.

| Class | Formats | Behavior |
|-------|---------|----------|
| `SDJWTCredentialAdapter` | vc+sd-jwt, dc+sd-jwt, dc+sd-jwt-did | format은 JWT typ 헤더(없으면 vct가 있을 때 dc+sd-jwt, 아니면 vc+sd-jwt). 클레임: 예약어가 아닌 페이로드 클레임과 disclosure, 중첩 _sd 반영. 메타데이터: vct, _sd_alg, iss, cnf. meta: vct_values. trusted_authorities: x509_san_dns, x509_san_uri는 iss 클레임과 비교. aki는 parse가 채우지 않는 메타데이터에서 읽으므로 항상 불일치 |
| `OpenDIDVCCredentialAdapter` | opendid_vc | VP JSON을 파싱해 첫 VC만 사용. 클레임은 claim code를 키로, 값은 claim 객체 전체(code, caption, type, format, hideValue, value). 매칭은 path[0]을 code로 보고 claim의 value를 비교. 메타데이터: credential_schema_id, credential_schema_type, issuer, holder, vc_types. meta: credential_schema_id_values. trusted_authorities: x509_san_dns, x509_san_uri는 issuer와 비교 |
| `MDocCredentialAdapter` | mso_mdoc, mso_mdoc-did | DeviceResponse의 첫 문서를 사용. IssuerAuth에 kid가 있으면 mso_mdoc-did. 클레임: namespace → {elementIdentifier: value}(값이 공개되지 않았으면 namespace → {_info}). 매칭은 namespace + claim_name("namespace.claimName") 또는 path. 메타데이터: docType, version, status. meta: doctype_value. trusted_authorities: x509_san_dns, x509_san_uri, aki는 parse가 채우지 않는 메타데이터 키에서 읽으므로 항상 불일치 |

<br>

## 2.4 JWSSigner

### Declaration

```java
public interface JWSSigner {
    byte[] sign(String signingInput) throws OID4VPException;
}
```

### Description
`JWS 서명 입력(base64url(header).base64url(payload))에 서명해 JWS 서명 바이트를 반환합니다. SignedJWT.sign이 호출합니다.`

### Implementations

`ECDSASigner`와 `RSASSASigner`는 `JWSSigner`를 구현합니다(이 절 참조). 추가 공개 멤버는 아래 생성자뿐입니다. sign은 ERR_CODE_JWS_SIGN_FAILED, ERR_CODE_JWS_INVALID_KEY, ERR_CODE_JWS_INVALID_FORMAT, ERR_CODE_CRYPTO_ALGORITHM_NOT_AVAILABLE의 OID4VPException을 던집니다.

| Constructor | Description |
|-------------|-------------|
| `ECDSASigner(PrivateKey privateKey)` | SHA256withECDSA로 ES256 서명. DER 서명은 64바이트 P1363으로 변환. P-256 키 필요. null이나 맞지 않는 키는 sign에서 ERR_CODE_JWS_INVALID_KEY |
| `ECDSASigner(CompactSigner compactSigner, String keyId)` | 서명 입력을 SHA-256으로 해시해 compactSigner.sign(keyId, hash) 호출(2.1 참조). 서명자가 null이거나 keyId가 공백이면 OID4VPException(ERR_CODE_JWS_INVALID_KEY)을 감싼 RuntimeException |
| `RSASSASigner(RSAPrivateKey privateKey)` | SHA256withRSA로 RS256 서명. 서명 길이를 모듈러스 길이에 맞춤 |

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
`설정 레코드(OID4VPConfigDto) 저장소 인터페이스입니다. SDK는 type이 "OID4VP"인 레코드에서 Verifier 설정을 읽습니다. JPA, 파일 등으로 구현할 수 있으며 InMemoryOID4VPRepository가 기본 구현체입니다.`

### Method Contract

| Method | Contract | SDK Caller |
|--------|----------|------------|
| `findByType(String type)` | 없으면 Optional.empty(), 예외 없음 | VerifierConfigService.init(시작 시, type "OID4VP"), getOID4VPConfig, reloadConfig, saveOID4VPConfig |
| `findById(Long id)` | 없으면 Optional.empty(), 예외 없음 | ConfigService.getConfigById, updateConfig, deleteConfig |
| `findAll()` | 모든 레코드. 없으면 null이 아닌 빈 목록 | ConfigService.getAllConfigs |
| `save(OID4VPConfigDto dto)` | id가 null이면 추가(id 부여, createdAt 설정), 아니면 갱신(type이 바뀔 수 있음). updatedAt 설정. id가 든 저장 DTO 반환 | VerifierConfigService.saveOID4VPConfig, ConfigService.createConfig, updateConfig |
| `deleteById(Long id)` | 삭제. 없으면 아무것도 안 함 | ConfigService.deleteConfig |
| `existsByType(String type)` | 그 type의 레코드가 있으면 true | ConfigService.createConfig, updateConfig |
| `count()` | 레코드 수 | SDK가 호출하지 않음 |

`InMemoryOID4VPRepository`는 `OID4VPRepository`를 구현합니다(이 절 참조). 빈 상태로 시작하며 레코드를 ID와 type 기준 `ConcurrentHashMap`에 두고, ID를 1부터 부여하고 createdAt, updatedAt을 설정합니다. 재시작하면 데이터가 사라지고 인스턴스 사이에 공유되지 않습니다. 빈 상태로 시작하므로 기본 빈만으로는 `VerifierConfigService`가 시작하지 못합니다. 설정을 미리 담은 빈을 등록합니다.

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
`ScopeToDCQLMapperService가 쓰는 scope → DCQL 쿼리 매핑(DCQLScopeMappingDto) 저장소 인터페이스입니다. JPA, 파일 등으로 구현할 수 있으며 InMemoryDCQLScopeMappingRepository가 기본 구현체입니다.`

### Method Contract

| Method | Contract | SDK Caller |
|--------|----------|------------|
| `findById(Long id)` | 없으면 Optional.empty(), 예외 없음 | ScopeToDCQLMapperService.getScopeMappingById, updateScopeMappingById, deleteScopeMappingById, toggleEnabledById |
| `findByScope(String scope)` | 없으면 Optional.empty(), 예외 없음 | ScopeToDCQLMapperService.saveScopeMapping, setEnabled |
| `findAllEnabled()` | enabled == true인 매핑(null은 비활성). 없으면 빈 목록 | ScopeToDCQLMapperService.init(시작 시), reloadMappings, getScopeMappings, 각 CRUD 변경 후 |
| `findAll()` | 비활성을 포함한 모든 매핑 | ScopeToDCQLMapperService.getAllScopeMappings |
| `save(DCQLScopeMappingDto dto)` | id가 null이면 추가(id 부여, createdAt 설정), 아니면 갱신. scope가 바뀌면 이전 scope로는 찾을 수 없어야 함. updatedAt 설정. id가 든 저장 DTO 반환 | ScopeToDCQLMapperService.saveScopeMapping, setEnabled, createScopeMapping, updateScopeMappingById, toggleEnabledById |
| `deleteById(Long id)` | 삭제. 없으면 아무것도 안 함 | ScopeToDCQLMapperService.deleteScopeMappingById |
| `deleteByScope(String scope)` | 삭제. 없으면 아무것도 안 함 | ScopeToDCQLMapperService.deleteScopeMapping |
| `existsByScope(String scope)` | 그 scope의 매핑이 있으면 true | ScopeToDCQLMapperService.createScopeMapping, updateScopeMappingById |
| `count()` | 매핑 수 | SDK가 호출하지 않음 |

`InMemoryDCQLScopeMappingRepository`는 `DCQLScopeMappingRepository`를 구현합니다(이 절 참조). 빈 상태로 시작하므로 매핑을 만들기 전에는 scope 요청이 실패합니다. 매핑을 ID와 scope 기준 `ConcurrentHashMap`에 두고, ID를 1부터 부여하고 createdAt, updatedAt을 설정합니다. save로 기존 매핑의 scope를 바꾸면 이전 scope 키가 scope 색인에 남습니다. 재시작하면 데이터가 사라지고 인스턴스 사이에 공유되지 않습니다.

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
| `success(T data)` | 성공 결과 생성 (HTTP 200) |
| `success(T data, String contentType)` | 성공 결과 생성 (커스텀 Content-Type) |
| `badRequest(String errorCode, String errorDescription)` | 400 오류 결과 생성 |
| `notFound(String errorCode, String errorDescription)` | 404 오류 결과 생성 |
| `serverError(String errorCode, String errorDescription)` | 500 오류 결과 생성 |
| `success()` | 데이터 없는 성공 결과 생성 (HTTP 200) |
| `failure(int httpStatus, String errorCode, String errorDescription)` | 지정한 HTTP 상태의 오류 결과 생성 |
| `failure(int httpStatus, String errorCode, String errorDescription, String state)` | 지정한 HTTP 상태와 state를 가진 오류 결과 생성 |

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
| transactionId | String | 트랜잭션 식별자 | M |
| state | String | State 파라미터 | M |
| nonce | String | Nonce 값 | M |
| dcqlQuery | String | DCQL 쿼리 JSON | M |
| responseMode | String | 응답 모드 | M |
| requestId | String | 요청 식별자 | M |
| status | String | 세션 상태 (CREATED, REQUEST_FETCHED, COMPLETED, FAILED, EXPIRED). 기본값 CREATED | M |
| clientMetadata | String | 머지된 클라이언트 메타데이터 JSON | O |
| requestUriFetchedAt | Long | request_uri 조회 시각(epoch ms). null이 아니면 이미 사용됨 | O |
| createdAt | Long | 생성 시각(epoch ms). TTL 확인에 사용 | M |
| expiresAt | Long | 만료를 확인한 시각(epoch ms) | O |
| updatedAt | Long | 수정 시각. SDK가 설정하지 않음 | O |
| vpToken | String | 검증 성공 후 VPTokenEncryptor로 암호화해 넣은 VP Token | O |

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

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| issuerPublicKey | String | Base64 인코딩된 발급자 압축 공개키 | M | |
| holderPublicKey | String | Base64 인코딩된 보유자 압축 공개키 | O | null이면 cnf.jwk에서 추출 |
| clientId | String | Verifier의 Client ID | M | aud 클레임 검증용 |
| nonce | String | 예상 Nonce 값 | M | |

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
        private List<List<String>> claimSets;          // 클레임 쿼리 ID 배열의 배열
        private List<TrustedAuthority> trustedAuthorities;
        private String purpose;
        private Boolean multiple;                       // 이 쿼리에 대해 복수 크리덴셜 허용
        private Boolean requireCryptographicHolderBinding;
    }

    @Data
    @Builder
    public static class ClaimQuery {
        private String id;
        private List<Object> path;      // JSON 기반 크리덴셜용 (SD-JWT, W3C VC)
        private String namespace;        // mdoc용: e.g., "org.iso.18013.5.1"
        private String claimName;        // mdoc용: e.g., "family_name"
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
        private List<List<String>> options;  // 각 옵션은 크리덴셜 ID 목록
        private Boolean required;            // 스펙상 기본값 true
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
| `getClaim(String claimName)` | Object | 특정 클레임 값 조회 |
| `hasClaim(String claimName)` | boolean | 클레임 존재 여부 확인 |
| `getMetadataValue(String key)` | Object | 메타데이터 값 조회 |
| `getNativeCredentialAs(Class<T> type)` | T | 네이티브 Credential 캐스팅 |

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

JSON 속성 이름은 위 필드 이름과 같습니다(예: `{"baseUrl": "...", "clientId": {"scheme": "...", "value": "..."}}`).

### Property

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|---------|
| baseUrl | String | Verifier의 공개 기본 URL | M | 응답, 요청, fragment 콜백 URL의 앞부분 |
| clientName | String | 클라이언트 메타데이터의 client_name | O |  |
| invocationScheme | String | Authorization Request URI의 scheme | O | 기본값 "openid4vp://" |
| clientId.scheme | String | Client identifier prefix(decentralized_identifier, x509_san_dns 등) | M |  |
| clientId.value | String | Client identifier 값 | M | client_id = scheme + ":" + value |
| session.sessionTtl | long | 세션 유효 시간(밀리초) | O | 기본값 300000 |
| endpoints.response | String | 응답 엔드포인트 경로 | O | 기본값 "/oid4vp/response" |
| endpoints.request | String | request_uri 엔드포인트 경로 | O | 기본값 "/oid4vp/request" |
| endpoints.fragmentCallback | String | fragment 콜백 경로 | O | 기본값 "/oid4vp/fragment/callback" |
| clientMetadata.vpFormatsSupported | Map\<String, Object\> | 클라이언트 메타데이터의 vp_formats_supported | O | 기본값 빈 맵 |
| crypto.vpTokenEncryptionKey | String | 저장 VP Token용 Base64 32바이트 AES 키 | M | 없으면 VPTokenEncryptor 생성 실패. VPTokenEncryptor.generateKey()로 생성 |
| encryption.alg | String | 애플리케이션이 알리는 JWE alg | O | 기본값 "ECDH-ES" |
| encryption.enc | String | 애플리케이션이 알리는 JWE enc | O | 기본값 "A256GCM" |
| verification.skipX5cChainValidation | boolean | true면 x5c 기반 credential의 서명 검증을 아예 생략 | O | 기본값 false |
| verification.enforceClaimConstraints | boolean | true면 DCQL claim 제약(values, value, min, max) 확인 | O | 기본값 false |

### Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getResponseUrl()` | String | baseUrl + endpoints.response |
| `getRequestUrl()` | String | baseUrl + endpoints.request |
| `getFragmentCallbackUrl()` | String | baseUrl + endpoints.fragmentCallback |
| `buildClientId()` | String | clientId.scheme + ":" + clientId.value (예: "decentralized_identifier:did:example:verifier") |

`encryption`은 애플리케이션이 암호화된 Authorization Response(`direct_post.jwt`)에 대해 Wallet에 알리는 값이다. `JweResponseDecryptor`는 이 값과 관계없이 항상 `ECDH-ES`와 `A256GCM`만 허용하므로 기본값을 유지한다.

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

`OID4VPHelperService.convertValidationResult`(1.5.18)가 반환합니다.

### Property

| Parameter | Type | Description | **M/O** |
|-----------|------|-------------|---------|
| success | boolean | 검증 성공이면 true | M |
| message | String | 오류나 경고를 포함한 검증 메시지 | M |
| data | List\<Map\<String, Object\>\> | 추가 데이터. convertValidationResult는 채우지 않음 | O |
| valid | boolean | ValidationResult.isValid()와 같음 | M |
| credentialCount | Integer | credential query 수 | M |
| credentialSetCount | Integer | credential set 수. convertValidationResult는 채우지 않음 | O |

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

`DCQLScopeMappingRepository`(2.6)의 레코드 타입입니다.

### Property

| Parameter | Type | Description | **M/O** |
|-----------|------|-------------|---------|
| id | Long | 매핑 ID. 추가 시 저장소가 부여 | O |
| scope | String | Scope 값(유일) | M |
| dcqlQuery | String | DCQL 쿼리 JSON | M |
| description | String | 설명 | O |
| enabled | Boolean | 매핑 사용 여부. 빌더 기본값 true | M |
| createdAt | LocalDateTime | 생성 시각. 저장소가 설정 | O |
| updatedAt | LocalDateTime | 수정 시각. 저장소가 설정 | O |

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

`OID4VPRepository`(2.5)의 레코드 타입입니다.

### Property

| Parameter | Type | Description | **M/O** |
|-----------|------|-------------|---------|
| id | Long | 레코드 ID. 추가 시 저장소가 부여 | O |
| type | String | 레코드 유형(유일). SDK는 "OID4VP"를 읽음 | M |
| config | String | OID4VPConfig JSON | M |
| createdAt | LocalDateTime | 생성 시각. 저장소가 설정 | O |
| updatedAt | LocalDateTime | 수정 시각. 저장소가 설정 | O |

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

`ClientMetadataService.createClientMetadata`(1.9.1)가 반환하는 `org.omnione.did.oid4vc.oid4vp.dto.ClientMetadata`입니다. `OID4VPConfig.ClientMetadata`와 다른 클래스입니다.

### Property

| Parameter | Type | Description | **M/O** |
|-----------|------|-------------|---------|
| clientName | String | client_name | O |
| vpFormatsSupported | Map\<String, Object\> | vp_formats_supported | M |

<br>

# 4. 보조 유틸리티

SDK 구현을 돕는 보조 클래스입니다. 같은 일을 하는 주요 API가 있으면 주요 API를 쓰는 것을 권장합니다.

## 4.1 MultibaseUtils

정적 메서드만 있으며 인스턴스를 만들 수 없습니다.

| Method | Description |
|--------|-------------|
| `static byte[] decodeMultibase(String multibase) throws OID4VPException` | "z"(base58btc) 또는 "m"(표준 Base64)를 디코딩. null이나 빈 입력은 ERR_CODE_GENERAL_NULL_PARAMETER, 다른 prefix는 ERR_CODE_CRYPTO_UNSUPPORTED_FORMAT. 잘못된 Base64는 IllegalArgumentException |
| `static byte[] decodeBase58(String input) throws OID4VPException` | Base58(Bitcoin 알파벳)을 앞쪽 0 바이트를 유지해 디코딩. null이나 빈 입력은 빈 배열, 잘못된 문자는 ERR_CODE_CRYPTO_DECODE_FAILED |
| `static byte[] uncompressPublicKey(byte[] compressedKey) throws OID4VPException` | 33바이트 압축 P-256 키를 65바이트(0x04, X, Y)로 변환. 0x04로 시작하는 65바이트 키는 그대로 반환. ERR_CODE_GENERAL_NULL_PARAMETER, ERR_CODE_CRYPTO_INVALID_KEY_LENGTH, ERR_CODE_JWS_INVALID_KEY(잘못된 prefix). 곡선 위의 점인지는 확인하지 않음 |
| `static byte[] toFixedLengthBytes(BigInteger value, int length)` | value의 빅엔디언 바이트를 왼쪽에서 채우거나 잘라 length 길이로 반환 |

<br>

## 4.2 JwkUtils

정적 메서드만 있으며 인스턴스를 만들 수 없습니다. AuthorizationService가 jwk 헤더를 만들 때 씁니다.

| Method | Description |
|--------|-------------|
| `static Map<String, Object> buildJwkFromMultibase(String publicKeyMultibase, String keyId) throws OID4VPException` | Multibase 압축 P-256 키로 {kty: EC, crv: P-256, x, y, kid}를 만듦. keyId가 null이나 빈 문자열이면 kid 생략. MultibaseUtils 오류는 그대로 던짐 |
| `static Map<String, Object> buildJwkFromMultibase(String publicKeyMultibase) throws OID4VPException` | 위와 같고 kid 없음 |

<br>

## 4.3 DCQLPathProcessor

DCQL claim path(문자열, 정수, null의 목록)용 정적 보조 메서드입니다. DCQLQueryValidator가 isValidPath를 씁니다.

| Method | Description |
|--------|-------------|
| `static boolean isIndexBasedPath(List<Object> path)` | path 원소가 하나이고 Integer이면 true |
| `static Integer extractIndex(List<Object> path)` | 인덱스 기반 path이면 그 인덱스, 아니면 null |
| `static String pathToClaimName(List<Object> path)` | 원소를 "."로 이음(null은 "*"). path가 비었거나 다른 유형 원소가 있으면 null |
| `static boolean isValidPath(List<Object> path)` | path가 비어 있지 않고 모든 원소가 String, Integer, null이면 true |
| `static Object navigatePath(Object root, List<Object> path)` | 맵 키, 목록 인덱스, null 와일드카드를 따라감(결과는 목록으로 평탄화). 없으면 null |

<br>

## 4.4 ClaimMatchingHelper

JSON 기반 어댑터(와 mdoc 어댑터의 path 대체 처리)가 쓰는 정적 보조 메서드입니다. CredentialAdapter를 구현할 때 쓸 수 있습니다.

| Method | Description |
|--------|-------------|
| `static Set<String> extractMatchingClaimsByPath(Map<String, Object> allClaims, List<DCQLQuery.ClaimQuery> claimQueries)` | path로 맞는 클레임 이름("name", "a.b", "a[0]"). claimQueries가 null이나 비면 최상위 이름 전체. path가 없거나 String으로 시작하지 않는 질의는 건너뜀 |
| `static boolean meetsConditions(DCQLQuery.ClaimQuery claimQuery, Object actualValue)` | actualValue가 null이면 false. 아니면 values(contains, Java equals), value(equals), min, max(숫자나 문자열. 다른 유형 조합은 통과)를 확인 |

<br>

## 4.5 RequestObjectBuilder

요청 객체를 만드는 공개 메서드가 없으므로(build 메서드가 private) SDK 밖에서는 인스턴스를 쓸 수 없습니다. 대신 AuthorizationService.getAuthorizationRequest나 SignedJWT와 JWSSigner를 사용합니다.

| Method | Description |
|--------|-------------|
| `RequestObjectBuilder(PrivateKey verifierPrivateKey, String verifierId)` | 키가 null이거나 verifierId가 공백이면 OID4VPException(ERR_CODE_GENERAL_INVALID_PARAMETER)을 감싼 RuntimeException |
| `RequestObjectBuilder(CompactSigner compactSigner, String keyId, String keyAlgorithm, String verifierId)` | 인자가 null이거나 공백이면 OID4VPException(ERR_CODE_GENERAL_INVALID_PARAMETER)을 감싼 RuntimeException |

<br>
