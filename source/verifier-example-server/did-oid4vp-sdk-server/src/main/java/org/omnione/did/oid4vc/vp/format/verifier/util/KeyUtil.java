package org.omnione.did.oid4vc.vp.format.verifier.util;

import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Security;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import org.bouncycastle.jce.ECNamedCurveTable;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
import org.bouncycastle.jce.spec.ECPublicKeySpec;
import org.bouncycastle.math.ec.ECPoint;

public class KeyUtil {
    static {
        // Register BouncyCastle provider
        Security.addProvider(new BouncyCastleProvider());
    }
    public static PublicKey getPublicKeyObject(byte[] publicKeyBytes) {
      try {
        KeyFactory keyFactory = KeyFactory.getInstance("EC");
        X509EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(publicKeyBytes);
        return keyFactory.generatePublic(publicKeySpec);
      } catch (Exception e) {
        throw new RuntimeException("Failed to generate PublicKey object", e);
      }
    }

    public static byte[] unCompressPublicKey(byte[] compressedPublicKey) {
      try {
        ECNamedCurveParameterSpec ecParams = ECNamedCurveTable.getParameterSpec("Secp256r1");
        ECPoint uncompressedPoint = ecParams.getCurve().decodePoint(compressedPublicKey);
        ECPublicKeySpec pubKeySpec = new ECPublicKeySpec(uncompressedPoint, ecParams);

        // Use BouncyCastle provider for EC key generation
        KeyFactory keyFactory = KeyFactory.getInstance("EC", "BC");
        return keyFactory.generatePublic(pubKeySpec).getEncoded();
      } catch (Exception e) {
        throw new RuntimeException("Failed to uncompress public key", e);
      }
    }

    /**
     * Calculates the SHA-256 thumbprint of an X.509 certificate.
     *
     * @param base64Cert Base64-encoded DER certificate (from x5c array)
     * @return Base64url-encoded SHA-256 thumbprint
     */
    public static String calculateX5tS256(String base64Cert) {
      try {
        byte[] certBytes = Base64.getDecoder().decode(base64Cert);
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] thumbprint = digest.digest(certBytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(thumbprint);
      } catch (Exception e) {
        throw new IllegalArgumentException("Failed to calculate certificate thumbprint: " + e.getMessage(), e);
      }
    }
}
