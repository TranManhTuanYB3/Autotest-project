package api;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleApiTest extends BaseApiTest {

    @Test
    @Description("GET request on configured API host - verify status 200")
    @Severity(SeverityLevel.CRITICAL)
    public void sampleGetRequest() {
        Response response = ApiHelper.get(requestSpec, "/public");
        response.then().statusCode(200);
        Assert.assertTrue(response.getBody().asString() != null);
    }
}