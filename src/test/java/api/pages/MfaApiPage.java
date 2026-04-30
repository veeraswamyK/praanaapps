package api.pages;

import api.endpoints.ApiEndpoints;
import core.ConfigManager;
import enums.HttpMethod;
import io.restassured.response.Response;
import utils.RestClient;

import java.util.Map;

public class MfaApiPage {

    private final String baseUrl;
    private final String token;

    public MfaApiPage(String token) {
        this.baseUrl = ConfigManager.getAuthBaseUrl();
        this.token   = token;
    }

    public Response sendMfa(Map<String, Object> payload) {
        return RestClient.execute(HttpMethod.POST, baseUrl, ApiEndpoints.MFA_SEND, payload, token);
    }
}
