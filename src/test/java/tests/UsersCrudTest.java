package tests;

import constants.Endpoints;
import model.User;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class UsersCrudTest extends BaseTest {

    @Test
    public void createUser_shouldReturnUserWithId() {
        User newUser = new User("Mikheil Akobidze", "topena", "mikheil@anywhere.com");

        given()
            .spec(requestSpec)
            .body(newUser)
        .when()
            .post(Endpoints.USERS)
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("name", equalTo(newUser.getName()));
    }

    @Test
    public void getUser_shouldReturnRequestedUser() {

        int userId = 1;
        given().
            spec(requestSpec).
            pathParams("id", userId).
        when().
            get(Endpoints.USER_BY_ID).
        then().
            statusCode(200).
            body("id", equalTo(userId));
    }

    @Test
    public void updateUser_shouldReturnUpdatedUser() {

        int userId = 1;
        User updatedUser = new User("Updated Name", "UpdatedUsername", "Updated@anywhere.com");
        given().
            spec(requestSpec).
            pathParams("id", userId).
            body(updatedUser).
        when().
            put(Endpoints.USER_BY_ID).
        then().
            statusCode(200).
            body("name", equalTo(updatedUser.getName()));
    }

    @Test
    public void deleteUser_shouldReturnStatusCode200() {
        int userId = 1;
        given().
                spec(requestSpec).
                pathParams("id", userId).
            when().
                delete(Endpoints.USER_BY_ID).
            then().
                statusCode(200);
    }
}
