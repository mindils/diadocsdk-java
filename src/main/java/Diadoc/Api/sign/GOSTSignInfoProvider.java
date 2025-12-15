package Diadoc.Api.sign;

import java.security.Signature;
import java.security.cert.X509Certificate;

public class GOSTSignInfoProvider {
    private GOSTSignType gostSignType;

    public GOSTSignInfoProvider(X509Certificate certificate) {
        gostSignType = getGOSTType(certificate);
    }

    public Signature getSignatureInstance() {
        throw new UnsupportedOperationException(
            "GOST signature requires CryptoPro JCP which is not included in this build."
        );
    }

    public String getDigestOID() {
        throw new UnsupportedOperationException(
            "GOST digest OID requires CryptoPro JCP which is not included in this build."
        );
    }

    public String getSignOID() {
        throw new UnsupportedOperationException(
            "GOST sign OID requires CryptoPro JCP which is not included in this build."
        );
    }

    private GOSTSignType getGOSTType(X509Certificate cert) {
        if (cert.getSigAlgOID().equals("1.2.643.2.2.3")) {
            return GOSTSignType.GOST2001;
        }
        if (cert.getSigAlgOID().equals("1.2.643.7.1.1.3.2")) {
            return GOSTSignType.GOST2012;
        }
        throw new IllegalArgumentException(String.format("OID %s not supported", cert.getSigAlgOID()));
    }
}
