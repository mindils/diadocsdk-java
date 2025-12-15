package Diadoc.Api.auth;

import Diadoc.Api.exceptions.DiadocSdkException;
import Diadoc.Api.httpClient.DiadocHttpClient;
import org.apache.http.client.methods.RequestBuilder;
import org.apache.http.client.utils.URIBuilder;

import java.io.IOException;
import java.net.URISyntaxException;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * Простой клиент авторизации без КриптоПро JCP.
 * Поддерживает только авторизацию по логину/паролю.
 *
 * Пример использования:
 * <pre>
 * DiadocApi api = new DiadocApi("your-api-key", "https://diadoc-api.kontur.ru");
 * api.getSimpleAuthClient().authenticate("login@example.com", "password");
 *
 * // Теперь можно использовать API
 * var orgs = api.getOrganizationClient().getMyOrganizations();
 * </pre>
 */
public class SimpleAuthenticateClient {

    private final DiadocHttpClient diadocHttpClient;

    public SimpleAuthenticateClient(DiadocHttpClient diadocHttpClient) {
        this.diadocHttpClient = diadocHttpClient;
    }

    /**
     * Авторизация по логину и паролю через простой endpoint /Authenticate
     * (как в Python SDK)
     *
     * @param login логин пользователя (email)
     * @param password пароль
     * @throws DiadocSdkException в случае ошибки авторизации
     */
    public void authenticate(String login, String password) throws DiadocSdkException {
        if (login == null || login.isEmpty()) {
            throw new IllegalArgumentException("login cannot be null or empty");
        }
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("password cannot be null or empty");
        }

        try {
            diadocHttpClient.clearCredentials();

            var request = RequestBuilder
                    .post(new URIBuilder(diadocHttpClient.getBaseUrl())
                            .setPath("/Authenticate")
                            .addParameter("login", login)
                            .addParameter("password", password)
                            .build());

            var response = diadocHttpClient.performRequest(request);
            String token = new String(response, UTF_8).trim();

            diadocHttpClient.setCredentials(token);
        } catch (URISyntaxException | IOException ex) {
            throw new DiadocSdkException(ex);
        }
    }

    /**
     * Авторизация по уже имеющемуся токену
     * (полезно если токен был сохранён ранее)
     *
     * @param token токен авторизации
     */
    public void authenticateWithToken(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("token cannot be null or empty");
        }
        diadocHttpClient.setCredentials(token);
    }

    /**
     * Получить текущий токен авторизации
     * (можно сохранить для последующего использования)
     *
     * @return токен или null если не авторизован
     */
    public String getAuthToken() {
        return diadocHttpClient.getAuthToken();
    }

    /**
     * Проверить, авторизован ли клиент
     */
    public boolean isAuthenticated() {
        return diadocHttpClient.isAuthenticated();
    }

    /**
     * Очистить авторизацию
     */
    public void logout() {
        diadocHttpClient.clearCredentials();
    }
}