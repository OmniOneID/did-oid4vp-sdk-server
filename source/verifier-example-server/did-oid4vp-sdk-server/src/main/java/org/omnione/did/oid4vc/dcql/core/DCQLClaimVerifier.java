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

package org.omnione.did.oid4vc.dcql.core;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.omnione.did.oid4vc.dcql.core.credential.CredentialAdapter;
import org.omnione.did.oid4vc.dcql.core.credential.CredentialAdapterRegistry;
import org.omnione.did.oid4vc.dcql.core.credential.ParsedCredential;
import org.omnione.did.oid4vc.dcql.datamodel.DCQLQuery;
import org.omnione.did.oid4vc.dcql.exception.DCQLException;

import lombok.extern.slf4j.Slf4j;

/**
 * Verifies that a presented credential satisfies the claim-level constraints
 * declared in a DCQL {@code CredentialQuery.claims} entry.
 *
 * <p>Only the {@code claims} array is evaluated. The {@code claim_sets} logical
 * grouping is intentionally not supported; callers should check for its presence
 * and handle it separately.
 */
@Slf4j
public final class DCQLClaimVerifier {

  private static final CredentialAdapterRegistry REGISTRY = CredentialAdapterRegistry.getInstance();

  private DCQLClaimVerifier() {
  }

  /**
   * Verifies that every claim query in {@code claimQueries} is satisfied by the
   * given parsed credential.
   *
   * @param credential    parsed credential to evaluate
   * @param claimQueries  DCQL claim constraints (may be null or empty)
   * @return {@link ClaimVerificationResult#success()} on success, or a failure
   *     result describing the first unsatisfied claim query
   * @throws DCQLException if no adapter is registered for the credential format
   */
  public static ClaimVerificationResult verify(ParsedCredential credential,
      List<DCQLQuery.ClaimQuery> claimQueries) throws DCQLException {

    if (claimQueries == null || claimQueries.isEmpty()) {
      return ClaimVerificationResult.success();
    }

    Optional<CredentialAdapter> adapterOpt = REGISTRY.findAdapter(credential.getFormat());
    if (adapterOpt.isEmpty()) {
      throw new DCQLException("No adapter registered for format: " + credential.getFormat());
    }
    CredentialAdapter adapter = adapterOpt.get();

    for (DCQLQuery.ClaimQuery claimQuery : claimQueries) {
      Set<String> matched = adapter.extractMatchingClaims(
          credential, Collections.singletonList(claimQuery));

      if (matched == null || matched.isEmpty()) {
        String descriptor = describe(claimQuery);
        log.debug("DCQL claim verification failed for {}", descriptor);
        return ClaimVerificationResult.failure(descriptor);
      }
    }

    return ClaimVerificationResult.success();
  }

  private static String describe(DCQLQuery.ClaimQuery claimQuery) {
    if (claimQuery.getNamespace() != null && claimQuery.getClaimName() != null) {
      return claimQuery.getNamespace() + "." + claimQuery.getClaimName();
    }
    if (claimQuery.getPath() != null) {
      return "path=" + claimQuery.getPath();
    }
    if (claimQuery.getId() != null) {
      return "id=" + claimQuery.getId();
    }
    return "<unknown claim>";
  }

  /** Outcome of a claim verification run. */
  public static final class ClaimVerificationResult {
    private final boolean satisfied;
    private final String failedClaim;

    private ClaimVerificationResult(boolean satisfied, String failedClaim) {
      this.satisfied = satisfied;
      this.failedClaim = failedClaim;
    }

    public static ClaimVerificationResult success() {
      return new ClaimVerificationResult(true, null);
    }

    public static ClaimVerificationResult failure(String failedClaim) {
      return new ClaimVerificationResult(false, failedClaim);
    }

    public boolean isSatisfied() {
      return satisfied;
    }

    public String getFailedClaim() {
      return failedClaim;
    }
  }
}
