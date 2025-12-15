package Diadoc.Api.auth;

import Diadoc.Api.httpClient.DiadocHttpClient;
import org.apache.http.client.CredentialsProvider;

/**
 * Менеджер авторизации (для обратной совместимости).
 *
 * @deprecated Рекомендуется использовать {@link SimpleAuthenticateClient} напрямую
 *             через {@code api.getSimpleAuthClient().authenticate(login, password)}
 */
@Deprecated
public class AuthManager {

    private final DiadocHttpClient diadocHttpClient;

    public AuthManager(DiadocHttpClient diadocHttpClient) {
        if (diadocHttpClient == null) {
            throw new IllegalArgumentException("diadocHttpClient cannot be null");
        }
        this.diadocHttpClient = diadocHttpClient;
    }

    /**
     * Получить провайдер учётных данных
     */
    public CredentialsProvider getCredentialsProvider() {
        return diadocHttpClient.getCredentialsProvider();
    }

    /**
     * Проверить, авторизован ли клиент
     */
    public boolean isAuthenticated() {
        return diadocHttpClient.isAuthenticated();
    }

    /**
     * Установить токен авторизации
     *
     * @param authToken токен авторизации (или null для сброса)
     */
    public void setCredentials(String authToken) {
        if (authToken == null || authToken.isEmpty()) {
            diadocHttpClient.clearCredentials();
        } else {
            diadocHttpClient.setCredentials(authToken);
        }
    }

    /**
     * Очистить авторизацию
     */
    public void clearCredentials() {
        diadocHttpClient.clearCredentials();
    }

    /**
     * Получить текущий токен авторизации
     *
     * @return токен или null если не авторизован
     */
    public String getAuthToken() {
        return diadocHttpClient.getAuthToken();
    }
}