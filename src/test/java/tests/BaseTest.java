package tests;

import constants.Endpoints;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    protected static RequestSpecification requestSpec;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        RestAssured.baseURI = Endpoints.BASE_URL;
        requestSpec = RestAssured.given().contentType("application/json");
    }
}
