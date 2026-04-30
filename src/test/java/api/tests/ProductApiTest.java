package api.tests;

import api.pages.ProductApiPage;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ApiDataUtil;
import utils.ResponseValidator;

import java.util.Map;

public class ProductApiTest {

    private ProductApiPage productApiPage;

    @BeforeClass
    public void setUp() {
        productApiPage = new ProductApiPage(null);
    }

    @Test(groups = {"smoke", "api"})
    public void testGetAllProductsReturns200() {
        Response response = productApiPage.getAllProducts();
        ResponseValidator.assertStatusCode(response, 200);
        ResponseValidator.assertFieldNotNull(response, "[0].title");
    }

    @Test(groups = {"regression", "api"})
    public void testGetProductByIdReturnsCorrectData() {
        Response response = productApiPage.getProductById(1);
        ResponseValidator.assertStatusCode(response, 200);
        ResponseValidator.assertField(response, "id", 1);
        ResponseValidator.assertFieldNotNull(response, "title");
    }

    @Test(groups = {"regression", "api"})
    public void testCreateProductFromJsonPayload() {
        Map<String, Object> payload = ApiDataUtil.loadAsMap("createProduct");
        Response response = productApiPage.createProduct(payload);
        ResponseValidator.assertStatusCode(response, 200);
        ResponseValidator.assertFieldNotNull(response, "id");
    }

    @Test(groups = {"regression", "api"})
    public void testCreateProductWithFieldOverride() {
        Map<String, Object> payload = ApiDataUtil.loadAsMap("createProduct");
        ApiDataUtil.modify(payload, "title", "Override Title");
        ApiDataUtil.modify(payload, "price", 5.99);
        Response response = productApiPage.createProduct(payload);
        ResponseValidator.assertStatusCode(response, 200);
        ResponseValidator.assertFieldNotNull(response, "id");
    }

    @Test(groups = {"regression", "api"})
    public void testUpdateProductFromJsonPayload() {
        Map<String, Object> payload = ApiDataUtil.loadAsMap("updateProduct");
        Response response = productApiPage.updateProduct(1, payload);
        ResponseValidator.assertStatusCode(response, 200);
        ResponseValidator.assertFieldNotNull(response, "title");
    }

    @Test(groups = {"regression", "api"})
    public void testDeleteProductReturns200() {
        Response response = productApiPage.deleteProduct(1);
        ResponseValidator.assertStatusCode(response, 200);
    }
}
