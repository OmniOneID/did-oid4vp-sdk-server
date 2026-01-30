package org.omnione.did.oid4vc.vp.format.verifier.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class IdentifierResult {

  public enum Type {
    SD_JWT_KID,
    SD_JWT_X5T_S256,
    LD_VC_DID,
  }

  private final Type type;
  private final String value;

  /**
   * Returns the raw value for backward compatibility.
   */
  public String getValue() {
    return value;
  }
}