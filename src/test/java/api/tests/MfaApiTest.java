package api.tests;

import api.models.MfaResponseModel;
import api.pages.MfaApiPage;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ApiDataUtil;
import utils.ResponseValidator;

import java.util.Map;

public class MfaApiTest {

    private MfaApiPage mfaApiPage;

    @BeforeClass
    public void setUp() {
        mfaApiPage = new MfaApiPage(null);
    }

    @Test(groups = {"smoke", "api"})
    public void testSendMfaOtp() {
        Map<String, Object> payload = ApiDataUtil.loadAsMap("mfaSend");
        Response response = mfaApiPage.sendMfa(payload);

        ResponseValidator.logResponse(response);
        ResponseValidator.assertStatusCode(response, 200);
        ResponseValidator.logResponseKeys(response);
        ResponseValidator.assertAllKeysNotNull(response);
    }

    @Test(groups = {"regression", "api"})
    public void testSendMfaResponseDeserializesToModel() {
        Map<String, Object> payload = ApiDataUtil.loadAsMap("mfaSend");
        Response response = mfaApiPage.sendMfa(payload);

        ResponseValidator.logResponse(response);
        ResponseValidator.assertStatusCode(response, 200);
        MfaResponseModel model = response.as(MfaResponseModel.class);

        Assert.assertNotNull(model.getStatus(),          "status should not be null");
        Assert.assertNotNull(model.getData(),             "data should not be null");
        Assert.assertNotNull(model.getData().getRequestId(),  "data.requestId should not be null");
        Assert.assertNotNull(model.getData().getMfaStatus(),  "data.mfaStatus should not be null");
    }
}
