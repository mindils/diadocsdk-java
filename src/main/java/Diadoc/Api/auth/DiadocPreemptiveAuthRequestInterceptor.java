package Diadoc.Api.auth;

import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.AuthState;
import org.apache.http.auth.Credentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.protocol.HttpContext;
import org.apache.http.protocol.HttpCoreContext;

/**
 * Перехватчик для preemptive-авторизации.
 * Добавляет заголовок Authorization к каждому запросу автоматически.
 */
public class DiadocPreemptiveAuthRequestInterceptor implements HttpRequestInterceptor {

    @Override
    public void process(final HttpRequest request, final HttpContext context) {
        AuthState authState = (AuthState) context.getAttribute(HttpClientContext.TARGET_AUTH_STATE);

        // Если схема авторизации ещё не инициализирована
        if (authState.getAuthScheme() == null) {
            CredentialsProvider credentialsProvider =
                    (CredentialsProvider) context.getAttribute(HttpClientContext.CREDS_PROVIDER);
            HttpHost targetHost =
                    (HttpHost) context.getAttribute(HttpCoreContext.HTTP_TARGET_HOST);

            if (credentialsProvider != null && targetHost != null) {
                AuthScope authScope = new AuthScope(targetHost.getHostName(), targetHost.getPort());
                Credentials credentials = credentialsProvider.getCredentials(authScope);

                if (credentials != null) {
                    // Создаём схему и устанавливаем credentials
                    DiadocAuthScheme authScheme = new DiadocAuthScheme();
                    authState.update(authScheme, credentials);
                }
            }
        }
    }
}