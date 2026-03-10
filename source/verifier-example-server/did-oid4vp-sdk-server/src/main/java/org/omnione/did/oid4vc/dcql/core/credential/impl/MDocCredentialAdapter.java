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

package org.omnione.did.oid4vc.dcql.core.credential.impl;

import com.upokecenter.cbor.CBORObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.omnione.did.mdoc.core.oid4vp.MDocParser;
import org.omnione.did.mdoc.exception.MdocException;
import org.omnione.did.oid4vc.dcql.core.credential.CredentialAdapter;
import org.omnione.did.oid4vc.dcql.core.credential.ParsedCredential;
import org.omnione.did.oid4vc.dcql.exception.DCQLException;

/**
 * CredentialAdapter implementation for mDoc (ISO 18013-5) credentials.
 * Supports format: mso_mdoc
 */
@Slf4j
public class MDocCredentialAdapter implements CredentialAdapter {

    private static final Set<String> SUPPORTED_FORMATS = Set.of("mso_mdoc");

    private static final Set<String> RESERVED_CLAIMS = Set.of(
        "docType", "version", "status", "validityInfo", "deviceKeyInfo"
    );

    @Override
    public Set<String> getSupportedFormats() {
        return SUPPORTED_FORMATS;
    }

    @Override
    public boolean supports(String format) {
        return format != null && SUPPORTED_FORMATS.contains(format);
    }

    @Override
    public ParsedCredential parse(String rawCredential) throws DCQLException {
        if (rawCredential == null || rawCredential.trim().isEmpty()) {
            throw new DCQLException("Raw credential cannot be null or empty");
        }

        try {
            CBORObject deviceResponse = MDocParser.decodeDeviceResponse(rawCredential);
            CBORObject document = MDocParser.extractFirstDocument(rawCredential);

            String docType = document.get("docType") != null
                ? document.get("docType").AsString()
                : "unknown";

            Map<String, Object> allClaims = extractClaimsFromNameSpaces(document);
            Map<String, Object> baseClaims = new HashMap<>(allClaims);

            Map<String, Object> metadata = new HashMap<>();
            metadata.put("docType", docType);

            CBORObject version = deviceResponse.get("version");
            if (version != null) {
                metadata.put("version", version.AsString());
            }

            CBORObject status = deviceResponse.get("status");
            if (status != null) {
                metadata.put("status", status.AsInt32Value());
            }

            return ParsedCredential.builder()
                .format("mso_mdoc")
                .rawCredential(rawCredential)
                .baseClaims(baseClaims)
                .allClaims(allClaims)
                .metadata(metadata)
                .nativeCredential(deviceResponse)
                .build();

        } catch (DCQLException e) {
            throw e;
        } catch (MdocException e) {
            throw new DCQLException("Failed to parse mDoc credential: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new DCQLException("Failed to parse mDoc credential: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean matchesMetadata(ParsedCredential credential, Map<String, Object> metadata) {
        if (metadata == null || metadata.isEmpty()) {
            return true;
        }

        // Check doctype_value (single value match)
        if (metadata.containsKey("doctype_value")) {
            String requiredDocType = metadata.get("doctype_value").toString();
            Object actualDocType = credential.getMetadataValue("docType");
            if (actualDocType == null || !requiredDocType.equals(actualDocType.toString())) {
                log.debug("doctype_value mismatch: required={}, actual={}", requiredDocType, actualDocType);
                return false;
            }
        }

        // Check doctype_values (list of allowed values)
        if (metadata.containsKey("doctype_values")) {
            @SuppressWarnings("unchecked")
            List<String> requiredDocTypes = (List<String>) metadata.get("doctype_values");
            Object actualDocType = credential.getMetadataValue("docType");
            if (actualDocType == null || !requiredDocTypes.contains(actualDocType.toString())) {
                log.debug("doctype_values mismatch: required={}, actual={}", requiredDocTypes, actualDocType);
                return false;
            }
        }

        log.debug("All mDoc metadata conditions satisfied");
        return true;
    }

    @Override
    public Map<String, Object> extractAllClaims(ParsedCredential credential) {
        return credential.getAllClaims();
    }

    @Override
    public Set<String> getReservedClaimNames() {
        return RESERVED_CLAIMS;
    }

    /**
     * Extracts claims from mDoc nameSpaces structure.
     * Iterates through issuerSigned.nameSpaces and extracts elementIdentifier/elementValue pairs.
     */
    private Map<String, Object> extractClaimsFromNameSpaces(CBORObject document) {
        Map<String, Object> claims = new HashMap<>();

        CBORObject issuerSigned = document.get("issuerSigned");
        if (issuerSigned == null) {
            return claims;
        }

        CBORObject nameSpaces = issuerSigned.get("nameSpaces");
        if (nameSpaces == null) {
            return claims;
        }

        for (CBORObject nsKey : nameSpaces.getKeys()) {
            String nameSpace = nsKey.AsString();
            CBORObject nsItems = nameSpaces.get(nsKey);

            Map<String, Object> nsClaims = new HashMap<>();
            if (nsItems != null && nsItems.getType() == CBORObject.FromObject(new byte[0]).getType()) {
                // Array of IssuerSignedItem (tagged CBOR)
                for (int i = 0; i < nsItems.size(); i++) {
                    CBORObject item = nsItems.get(i);
                    // Each item may be a tagged CBOR (tag 24)
                    CBORObject decoded = item;
                    if (item.isTagged()) {
                        decoded = CBORObject.DecodeFromBytes(item.GetByteString());
                    }

                    CBORObject elementId = decoded.get("elementIdentifier");
                    CBORObject elementValue = decoded.get("elementValue");

                    if (elementId != null) {
                        nsClaims.put(elementId.AsString(), cborToJava(elementValue));
                    }
                }
            }

            claims.put(nameSpace, nsClaims);
        }

        return claims;
    }

    /**
     * Converts a CBORObject to its Java equivalent.
     */
    private Object cborToJava(CBORObject cbor) {
        if (cbor == null || cbor.isNull()) {
            return null;
        }

        switch (cbor.getType()) {
            case TextString:
                return cbor.AsString();
            case Integer:
                return cbor.AsInt32Value();
            case Boolean:
                return cbor.AsBoolean();
            case FloatingPoint:
                return cbor.AsDouble();
            case ByteString:
                return cbor.GetByteString();
            case Array:
                List<Object> list = new ArrayList<>();
                for (int i = 0; i < cbor.size(); i++) {
                    list.add(cborToJava(cbor.get(i)));
                }
                return list;
            case Map:
                Map<String, Object> map = new HashMap<>();
                for (CBORObject key : cbor.getKeys()) {
                    map.put(key.AsString(), cborToJava(cbor.get(key)));
                }
                return map;
            default:
                return cbor.toString();
        }
    }
}
