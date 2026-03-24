package api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.RestAssured.given;

public class ApiHelper {

    private static final Logger log = LoggerFactory.getLogger(ApiHelper.class);

    public static Response get(RequestSpecification spec, String path) {
        log.info("GET {}", path);
        return given()
                .spec(spec)
                .when()
                .get(path);
    }

    public static Response post(RequestSpecification spec, String path, Object body) {
        log.info("POST {}", path);
        return given()
                .spec(spec)
                .body(body)
                .when()
                .post(path);
    }

    public static Response put(RequestSpecification spec, String path, Object body) {
        log.info("PUT {}", path);
        return given()
                .spec(spec)
                .body(body)
                .when()
                .put(path);
    }

    public static Response delete(RequestSpecification spec, String path) {
        log.info("DELETE {}", path);
        return given()
                .spec(spec)
                .when()
                .delete(path);
    }
}