package api;

import config.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SampleApiTest extends BaseApiTest {

    @BeforeMethod
    @Override
    public void setupApi() {
        super.setupApi();
        String apiBase = ConfigReader.get("apiBaseUrl", "");
        if (apiBase.isEmpty() || apiBase.contains("14.248.82.173")) {
            requestSpec = requestSpec.baseUri("https://jsonplaceholder.typicode.com");
        }
    }

    @Test
    @Description("Sample GET request - verify status 200")
    @Severity(SeverityLevel.CRITICAL)
    public void sampleGetRequest() {
        Response response = ApiHelper.get(requestSpec, "/posts/1");
        response.then().statusCode(200);
        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}