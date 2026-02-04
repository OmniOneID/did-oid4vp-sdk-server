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
    image:
        quality: 100
        fullPage: false
---

VP Verifier SDK Error
==

- Subject: VPVerifierSDKError
- Author: Suhyun Forten Lee
- Date: 2025-01-30
- Version: v1.0.0

| Version  | Date       | Changes         |
| -------- |------------| --------------- |
| v1.0.0   | 2025-01-30 | Initial version |

<div style="page-break-after: always;"></div>

# Table of Contents
- [Model](#model)
    - [Error Response](#error-response)
- [Error Code](#error-code)
    - [1. VP Token Processing (01xxx)](#1-vp-token-processing-01xxx)
    - [2. Crypto/Key (02xxx)](#2-cryptokey-02xxx)
    - [3. General (99xxx)](#3-general-99xxx)

# Model
## Error Response

### Description
```
Error struct for VP Verifier SDK. It has code and message pair.
Code starts with SSVPVRF.
```

### Declaration
```java
public class VPVerifierException extends Exception {
    protected final String errorCode;
    protected final String errorMsg;
    protected final String errorReason;
}
```

### Property

| Name        | Type   | Description                            | **M/O** | **Note** |
|-------------|--------|----------------------------------------|---------|----------|
| errorCode   | String | Error code. It starts with SSVPVRF    | M       |          |
| errorMsg    | String | Error message                          | M       |          |
| errorReason | String | Additional error reason/details        | O       |          |

<br>

# Error Code
## 1. VP Token Processing (01xxx)

| Error Code   | Error Message                          | Description | Action Required                                     |
|--------------|----------------------------------------|-------------|-----------------------------------------------------|
| SSVPVRF01000 | VP Token cannot be null or empty       | -           | Provide a valid VP Token.                           |
| SSVPVRF01001 | Failed to parse VP Token               | -           | Check VP Token format and structure.                |
| SSVPVRF01002 | Invalid credential format              | -           | Verify the credential format is supported.          |
| SSVPVRF01003 | No suitable verifier found             | -           | Register a VPTokenVerifier for the credential format. |
| SSVPVRF01004 | VP verification failed                 | -           | Check credential signatures and public keys.        |
| SSVPVRF01005 | X.509 certificate chain validation is not supported for this formatX.509 certificate chain validation is not supported for this format                 | -           | Verify the credential format is supported.                                  |

<br>

## 2. Crypto/Key (02xxx)

| Error Code     | Error Message                          | Description | Action Required                                      |
|----------------|----------------------------------------|-------------|------------------------------------------------------|
| SSVPVRF02000   | Cryptographic algorithm not available  | -           | Install required cryptographic provider (e.g., BouncyCastle). |
| SSVPVRF02001   | Invalid key                            | -           | Verify key format and validity.                      |
| SSVPVRF02002   | Failed to decode data                  | -           | Check data encoding format (Base64, etc.).           |

<br>

## 3. General (99xxx)

| Error Code     | Error Message                          | Description | Action Required                                      |
|----------------|----------------------------------------|-------------|------------------------------------------------------|
| SSVPVRF99000   | Invalid parameter                      | -           | Check parameter value and format.                    |
| SSVPVRF99001   | Parameter cannot be null               | -           | Provide a non-null value for the parameter.          |
| SSVPVRF99999   | Unexpected error occurred              | -           | Check logs for detailed error information.           |

<br>