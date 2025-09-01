package testcases;

import org.testng.annotations.Test;
import routes.Routes;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

public class UserTest extends BaseClass {

    //    Fetch All the users
    @Test
    public void getAllTheUsers() {
        given()
                .when()
                .get(Routes.GET_ALL_USERS)
                .then()
                .statusCode(200)
                .log().body()
                .body("size()", greaterThan(0));
    }

    @Test
    public void getUserWithID() {
        int userId = ConfigReader.getIntValue("config.properties","userId" );
        given()
                .pathParam("id", userId)
                .when()
                .get(Routes.GET_USER_BY_ID)
                .then()
                .statusCode(200)
                .log().body();

    }
}