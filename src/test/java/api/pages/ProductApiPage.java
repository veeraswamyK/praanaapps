package api.pages;

import api.endpoints.ApiEndpoints;
import enums.HttpMethod;
import io.restassured.response.Response;
import utils.RestClient;

import java.util.Map;

public class ProductApiPage {

    private final String token;

    public ProductApiPage(String token) {
        this.token = token;
    }

    public Response getAllProducts() {
        return RestClient.execute(HttpMethod.GET, ApiEndpoints.PRODUCTS, null, token);
    }

    public Response getProductById(int id) {
        return RestClient.execute(HttpMethod.GET, ApiEndpoints.PRODUCTS + "/" + id, null, token);
    }

    public Response createProduct(Map<String, Object> payload) {
        return RestClient.execute(HttpMethod.POST, ApiEndpoints.PRODUCTS, payload, token);
    }

    public Response updateProduct(int id, Map<String, Object> payload) {
        return RestClient.execute(HttpMethod.PUT, ApiEndpoints.PRODUCTS + "/" + id, payload, token);
    }

    public Response deleteProduct(int id) {
        return RestClient.execute(HttpMethod.DELETE, ApiEndpoints.PRODUCTS + "/" + id, null, token);
    }
}
