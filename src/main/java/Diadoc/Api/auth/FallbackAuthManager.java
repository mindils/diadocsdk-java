package Diadoc.Api.auth;

import Diadoc.Api.httpClient.DiadocHttpClient;
import org.apache.http.client.CredentialsProvider;

public class FallbackAuthManager implements IAuthManager {

    @Override
    public AuthenticateClient createAuthenticateClient(DiadocHttpClient httpClient) {
        return new AuthenticateClient(httpClient);
    }

    @Override
    public CredentialsProvider getCredentialsProvider() {
        return null;
    }

    @Override
    public AuthenticationType getAuthenticationType() {
        return AuthenticationType.DIADOC;
    }
}