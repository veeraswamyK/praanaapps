package utils;

import core.ConfigManager;
import enums.HttpMethod;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public final class RestClient {

    private RestClient() {}

    public static Response execute(HttpMethod method, String endpoint, Object payload, String token) {
        return execute(method, ConfigManager.getApiBaseUrl(), endpoint, payload, token);
    }

    public static Response execute(HttpMethod method, String baseUrl, String endpoint, Object payload, String token) {
        LoggerUtil.info(method + " " + baseUrl + endpoint);
        RequestSpecification req = buildRequest(baseUrl, token, payload);
        switch (method) {
            case GET:    return req.get(endpoint);
            case POST:   return req.post(endpoint);
            case PUT:    return req.put(endpoint);
            case DELETE: return req.delete(endpoint);
            default:     throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }
    }

    private static RequestSpecification buildRequest(String baseUrl, String token, Object payload) {
        RequestSpecification req = given()
                .baseUri(baseUrl)
                .contentType("application/json");
        if (token != null && !token.isBlank()) {
            req = req.header("Authorization", "Bearer " + token);
        }
        if (payload != null) {
            req = req.body(payload);
        }
        return req;
    }
}
