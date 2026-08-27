package tests;
import constants.Endpoints;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.instanceOf;

public class UsersResponseBodyTest extends BaseTest {

    @Test
    public void getUsers_shouldReturnArrayOfTenUsers() {
        int EXPECTED_USERS_COUNT = 10;

        given()
            .spec(requestSpec)
        .when()
            .get(Endpoints.USERS)
        .then()
            .log().ifValidationFails()
            .body("users", instanceOf(List.class))
            .body("users", hasSize(EXPECTED_USERS_COUNT));
    }
}
