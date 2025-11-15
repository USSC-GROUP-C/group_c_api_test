package testAPI;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import org.testng.annotations.Test;

public class users {

    public void setupBaseURI() {
        RestAssured.baseURI = "https://reqres.in";
    }

    @Test
    public void verifyThatListAllUsers() {

        given()
                .when()
                .get("/api/users?page=2")
                .then()
                .assertThat()
                .statusCode(200)
                .log().all();
    }

    @Test
    public void verifyThatUserIsCreated() {
        String body = """
                {
                "name": "John Doe",
                "job": "Automation Engineer"
                }
                """;

        given()
                .header("x-api-key", "reqres-free-v1")
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/users")
                .then()
                .assertThat()
                .statusCode(201)
                .body("id", notNullValue())
                .body("createdAt", notNullValue())
                .log().all();
    }

    @Test
    public void verfyUpdateUserJob() {
        String body = """
                {
                "name": "John Doe",
                "job": "Senior Automation Engineer"
                }
                """;

        given()
                .header("x-api-key", "reqres-free-v1")
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put("/api/users/2")
                .then()
                .assertThat()
                .statusCode(200)
                .body("job", contains("updatedAt"))
                .log().all();
    }
}
