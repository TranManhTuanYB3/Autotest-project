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

import java.net.URI;
import java.net.URISyntaxException;

public abstract class BaseApiTest {

    protected static final Logger log = LoggerFactory.getLogger(BaseApiTest.class);
    protected RequestSpecification requestSpec;

    @BeforeMethod
    public void setupApi() {
        String baseUri = ConfigReader.get("apiBaseUrl", "").trim();
        validateBaseUri(baseUri);

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .log(LogDetail.ALL)
                .build();

        log.info("API Base URI: {}", baseUri);
    }

    private void validateBaseUri(String baseUri) {
        if (baseUri.isEmpty()) {
            throw new IllegalStateException("Missing required config key: apiBaseUrl");
        }
        try {
            URI uri = new URI(baseUri);
            if (uri.getScheme() == null || uri.getHost() == null) {
                throw new IllegalStateException("Invalid apiBaseUrl, expected absolute URL: " + baseUri);
            }
        } catch (URISyntaxException e) {
            throw new IllegalStateException("Invalid apiBaseUrl syntax: " + baseUri, e);
        }
    }
}