package api.endpoints;

public final class ApiEndpoints {

    private ApiEndpoints() {}

    public static final String PRODUCTS      = "/products";
    public static final String PRODUCT_BY_ID = "/products/{id}";
    public static final String CATEGORIES    = "/products/categories";
    public static final String CARTS         = "/carts";

    public static final String MFA_SEND      = "/auth/api/v1/mfa/send";
}
