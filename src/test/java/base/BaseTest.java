package base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    protected static RequestSpecification request;

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://reqres.in/api"; // Sample API
        request = RestAssured.given()
                .header("Content-Type", "application/json");
    }
}
