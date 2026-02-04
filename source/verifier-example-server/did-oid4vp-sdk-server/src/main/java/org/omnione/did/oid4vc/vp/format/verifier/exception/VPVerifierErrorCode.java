/*
 * Copyright 2026 OmniOne.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.omnione.did.oid4vc.vp.format.verifier.exception;

/**
 * Error codes for VP Verifier module.
 */
public enum VPVerifierErrorCode implements VPVerifierErrorCodeInterface {

    // Base
    ERR_CODE_VP_VERIFIER_BASE("SSVPVRF", ""),

    // VP Token Processing (01)
    ERR_CODE_VP_BASE(ERR_CODE_VP_VERIFIER_BASE, "01", ""),
    ERR_CODE_VP_TOKEN_NULL(ERR_CODE_VP_BASE, "000", "VP Token cannot be null or empty"),
    ERR_CODE_VP_TOKEN_PARSE_FAILED(ERR_CODE_VP_BASE, "001", "Failed to parse VP Token"),
    ERR_CODE_VP_INVALID_CREDENTIAL(ERR_CODE_VP_BASE, "002", "Invalid credential format"),
    ERR_CODE_VP_NO_VERIFIER_FOUND(ERR_CODE_VP_BASE, "003", "No suitable verifier found"),
    ERR_CODE_VP_VERIFICATION_FAILED(ERR_CODE_VP_BASE, "004", "VP verification failed"),
    ERR_CODE_X5C_VALIDATION_NOT_SUPPORTED(ERR_CODE_VP_BASE, "005", "X.509 certificate chain validation is not supported for this format"),

    // Crypto/Key (02)
    ERR_CODE_CRYPTO_BASE(ERR_CODE_VP_VERIFIER_BASE, "02", ""),
    ERR_CODE_CRYPTO_ALGORITHM_NOT_AVAILABLE(ERR_CODE_CRYPTO_BASE, "000", "Cryptographic algorithm not available"),
    ERR_CODE_CRYPTO_INVALID_KEY(ERR_CODE_CRYPTO_BASE, "001", "Invalid key"),
    ERR_CODE_CRYPTO_DECODE_FAILED(ERR_CODE_CRYPTO_BASE, "002", "Failed to decode data"),

    // General (99)
    ERR_CODE_GENERAL_BASE(ERR_CODE_VP_VERIFIER_BASE, "99", ""),
    ERR_CODE_GENERAL_INVALID_PARAMETER(ERR_CODE_GENERAL_BASE, "000", "Invalid parameter"),
    ERR_CODE_GENERAL_NULL_PARAMETER(ERR_CODE_GENERAL_BASE, "001", "Parameter cannot be null"),
    ERR_CODE_GENERAL_UNEXPECTED_ERROR(ERR_CODE_GENERAL_BASE, "999", "Unexpected error occurred"),
    ;

    private final String code;
    private final String msg;

    VPVerifierErrorCode(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    VPVerifierErrorCode(VPVerifierErrorCode baseCode, String subCode, String msg) {
        this.code = baseCode.getCode() + subCode;
        this.msg = msg;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }

    /**
     * Finds an error code by its code string.
     *
     * @param code the code string to search for
     * @return the matching VPVerifierErrorCode
     * @throws VPVerifierException if no matching code is found
     */
    public static VPVerifierErrorCode getByCode(String code) throws VPVerifierException {
        for (VPVerifierErrorCode errorCode : VPVerifierErrorCode.values()) {
            if (errorCode.getCode().equals(code)) {
                return errorCode;
            }
        }
        throw new VPVerifierException(ERR_CODE_GENERAL_INVALID_PARAMETER, "Unknown error code: " + code);
    }
}