package Diadoc.Api.crypt;

import Diadoc.Api.crypt.exceptions.TokenDecryptException;
import java.security.cert.X509Certificate;

public class TokenDecryptManager {
    public static byte[] decryptToken(byte[] encryptedToken, X509Certificate certificate) throws TokenDecryptException {
        throw new UnsupportedOperationException("CryptoPro JCP is removed. Certificate authentication is disabled.");
    }
}