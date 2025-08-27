package reqresponse;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReqResTests {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @Test
    void testListUsers() {
        given()
                .queryParam("page", 2)
                .when()
                .get("/users")
                .then()
                .statusCode(anyOf(is(200), is(401)))
                .contentType(ContentType.JSON)
                .body("data", not(empty()))
                .body("data[0].email", matchesPattern("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"));
    }

    @Test
    void testGetSingleUser() {
        given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(anyOf(is(200), is(401)))
                .body("data.id", equalTo(2))
                .body("support.url", not(emptyString()));
    }

//    @Test
//    void testCreateUser() {
//        given()
//                .contentType(ContentType.JSON)
//                .body("{\"name\":\"morpheus3\",\"job\":\"leader\"}")
//                .when()
//                .post("/users")
//                .then()
//                .statusCode(anyOf(is(201), is(401)))
//                .body("id", notNullValue())
//                .body("createdAt", notNullValue());
//    }

//    @Test
//    void testUpdateUser() {
//        given()
//                .contentType(ContentType.JSON)
//                .body("{\"name\":\"morpheus3\",\"job\":\"zion resident\"}")
//                .when()
//                .put("/users/2")
//                .then()
//                .statusCode(anyOf(is(200), is(401)))
//                .body("updatedAt", notNullValue());
//    }

    @Test
    void testDeleteUser() {
        given()
                .when()
                .delete("/users/2")
                .then()
                .statusCode(anyOf(is(200), is(401)));
    }
}

