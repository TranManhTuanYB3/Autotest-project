package api;

import config.ConfigReader;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeMethod;

public abstract class BaseApiTest {

    protected static final Logger log = LoggerFactory.getLogger(BaseApiTest.class);
    protected RequestSpecification requestSpec;

    @BeforeMethod
    public void setupApi() {
        String baseUri = ConfigReader.get("apiBaseUrl");
        if (baseUri == null || baseUri.isEmpty()) {
            baseUri = ConfigReader.get("baseUrl");
        }

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .log(LogDetail.ALL)
                .build();

        log.info("API Base URI: {}", baseUri);
    }
}