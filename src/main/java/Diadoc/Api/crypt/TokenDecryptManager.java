package Diadoc.Api.crypt;

import Diadoc.Api.crypt.exceptions.TokenDecryptException;

import java.security.cert.X509Certificate;

public class TokenDecryptManager {
    public static byte[] decryptToken(byte[] encryptedToken, X509Certificate currentCert) throws TokenDecryptException {
        throw new UnsupportedOperationException(
            "Token decryption requires CryptoPro JCP which is not included in this build. " +
            "Use login/password authentication or OIDC authentication instead of certificate-based authentication."
        );
    }
}
