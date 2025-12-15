package Diadoc.Api.auth;

import Diadoc.Api.Proto.LoginPasswordProtos;
import Diadoc.Api.exceptions.DiadocSdkException;
import Diadoc.Api.httpClient.DiadocHttpClient;
import org.apache.http.client.methods.RequestBuilder;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.commons.codec.binary.StringUtils;

import java.io.IOException;
import java.net.URISyntaxException;
import java.security.cert.X509Certificate;

// УДАЛЕН проблемный импорт
// import static Diadoc.Api.Proto.ExternalServiceAuthInfoProtos.ExternalServiceAuthInfo;
import static java.nio.charset.StandardCharsets.UTF_8;

public class AuthenticateClient {
    private static final String V_3_AUTHENTICATE = "/V3/Authenticate";
    private final DiadocHttpClient diadocHttpClient;

    public AuthenticateClient(DiadocHttpClient diadocHttpClient) {
        this.diadocHttpClient = diadocHttpClient;
    }

    public void authenticate(String sid) throws DiadocSdkException {
        try {
            diadocHttpClient.clearCredentials();
            var request = RequestBuilder
                    .post(new URIBuilder(diadocHttpClient.getBaseUrl())
                            .setPath(V_3_AUTHENTICATE)
                            .addParameter("type", "sid")
                            .build())
                    .addHeader("Content-Type", "text/plain")
                    .setEntity(new ByteArrayEntity(sid.getBytes()));

            var response = diadocHttpClient.performRequest(request);
            diadocHttpClient.setCredentials(new String(response, UTF_8));
        } catch (URISyntaxException | IOException ex) {
            throw new DiadocSdkException(ex);
        }
    }

    public void authenticate(String login, String password) throws DiadocSdkException {
        try {
            diadocHttpClient.clearCredentials();

            var request = RequestBuilder
                    .post(new URIBuilder(diadocHttpClient.getBaseUrl())
                            .setPath(V_3_AUTHENTICATE)
                            .addParameter("type", "password")
                            .build())
                    .setEntity(new ByteArrayEntity(
                            LoginPasswordProtos.LoginPassword
                                    .newBuilder()
                                    .setLogin(login)
                                    .setPassword(password)
                                    .build()
                                    .toByteArray()));

            var response = diadocHttpClient.performRequest(request);
            diadocHttpClient.setCredentials(new String(response, UTF_8));
        } catch (IOException | URISyntaxException e) {
            throw new DiadocSdkException(e);
        }
    }

    // Заглушки для методов с сертификатами
    public void authenticate(X509Certificate currentCert, boolean autoConfirm) throws DiadocSdkException {
        throw new UnsupportedOperationException("Certificate auth disabled");
    }

    public void authenticate(X509Certificate currentCert) throws DiadocSdkException {
        throw new UnsupportedOperationException("Certificate auth disabled");
    }

    public void authenticateByThumbprint(String thumbprint) throws DiadocSdkException {
        throw new UnsupportedOperationException("Certificate auth disabled");
    }

    public void confirmAuthenticationByCertificate(X509Certificate currentCert, String token) throws DiadocSdkException {
        throw new UnsupportedOperationException("Certificate auth disabled");
    }

    public void confirmAuthenticationByCertificateThumbprint(String thumbprint, String token) throws DiadocSdkException {
        throw new UnsupportedOperationException("Certificate auth disabled");
    }

    // УДАЛЕН метод getExternalServiceAuthInfo, так как он требует отсутствующий Proto-класс.
    // Если он вам понадобится в будущем, придется восстановить ExternalServiceAuthInfo.proto и сгенерировать класс.
}