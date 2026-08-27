package tests;

import constants.Endpoints;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UsersStatusCodeTest extends BaseTest {

    @Test
    public void statusCodeTest() {
        given().
            spec(requestSpec).
        when().
            get(Endpoints.USERS).
        then().
            statusCode(200);
    }
}
