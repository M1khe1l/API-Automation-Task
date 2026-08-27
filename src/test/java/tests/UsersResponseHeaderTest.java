package tests;

import constants.Endpoints;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.notNullValue;

public class UsersResponseHeaderTest extends BaseTest {

    private static final String CONTENT_TYPE_HEADER = "Content-Type";
    private static final String EXPECTED_CONTENT_TYPE = "application/json; charset=utf-8";

    @Test
    public void getUsers_shouldContainContentTypeHeader() {
        given()
            .spec(requestSpec)
        .when()
            .get(Endpoints.USERS)
        .then()
            .header(CONTENT_TYPE_HEADER, notNullValue());
    }

    @Test
    public void getUsers_contentTypeHeaderShouldHaveExpectedValue() {
        given()
            .spec(requestSpec)
        .when()
            .get(Endpoints.USERS)
        .then()
                .contentType(EXPECTED_CONTENT_TYPE);
    }
}
