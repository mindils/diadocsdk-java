package Diadoc.Api;

import Diadoc.Api.crypt.exceptions.CertificateNotFoundException;
import java.security.cert.X509Certificate;

public class CertificateHelper {
    public static X509Certificate getCertificateByThumbprint(String thumbprint) throws CertificateNotFoundException {
        throw new UnsupportedOperationException("CryptoPro JCP is removed. Certificate operations are disabled.");
    }
}