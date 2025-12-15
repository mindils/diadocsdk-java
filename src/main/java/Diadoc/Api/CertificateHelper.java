package Diadoc.Api;

import Diadoc.Api.crypt.exceptions.CertificateNotFoundException;
import Diadoc.Api.sign.GOSTSignInfoProvider;
import org.apache.commons.codec.binary.Hex;

import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;

public class CertificateHelper {

    public static byte[] createCMS(
            byte[] buffer,
            byte[] sign,
            Certificate cert,
            boolean detached,
            GOSTSignInfoProvider gostSignInfoProvider) throws Exception {
        throw new UnsupportedOperationException(
            "CMS creation requires CryptoPro JCP which is not included in this build. " +
            "Use server-side signing or provide your own cryptographic implementation."
        );
    }

    public static byte[] CMSSign(byte[] data, PrivateKey key, Certificate cert,
                                 boolean detached) throws Exception {
        throw new UnsupportedOperationException(
            "CMS signing requires CryptoPro JCP which is not included in this build. " +
            "Use server-side signing or provide your own cryptographic implementation."
        );
    }

    public static byte[] sign(X509Certificate cert, byte[] data) throws Exception {
        throw new UnsupportedOperationException(
            "Certificate signing requires CryptoPro JCP which is not included in this build. " +
            "Use server-side signing or provide your own cryptographic implementation."
        );
    }

    public static PrivateKey getPrivateKey(X509Certificate cert, char[] password) {
        throw new UnsupportedOperationException(
            "Private key access requires CryptoPro JCP HDImageStore which is not included in this build."
        );
    }

    public static String CertificateToString(X509Certificate certificate) {
        String subject = certificate.getSubjectDN().getName();
        int cnStartIndex = subject.indexOf("CN=");
        if (cnStartIndex == -1) return subject;
        String commonName = subject.substring(cnStartIndex + 3);
        int commaIndex = commonName.indexOf(',');
        if (commaIndex == -1)
            commaIndex = commonName.indexOf(';');
        if (commaIndex == -1) return commonName;
        return commonName.substring(0, commaIndex);
    }

    public static String getThumbPrint(X509Certificate cert)
            throws NoSuchAlgorithmException, CertificateEncodingException {
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] der = cert.getEncoded();
        md.update(der);
        byte[] digest = md.digest();
        return new String(Hex.encodeHex(digest));
    }

    public static X509Certificate getCertificateByThumbprint(String thumbprint) throws CertificateNotFoundException {
        throw new UnsupportedOperationException(
            "Certificate store access requires CryptoPro JCP HDImageStore which is not included in this build. " +
            "Load your certificate using standard Java KeyStore."
        );
    }

    public static List<X509Certificate> getCertificatesFromPersonalStore() {
        throw new UnsupportedOperationException(
            "Certificate store access requires CryptoPro JCP HDImageStore which is not included in this build. " +
            "Load your certificates using standard Java KeyStore."
        );
    }

    public static X509Certificate getCertificateFromBytes(byte[] bytes) throws CertificateException {
        CertificateFactory certFactory = CertificateFactory.getInstance("X.509");
        return (X509Certificate) certFactory.generateCertificate(new ByteArrayInputStream(bytes));
    }
}
