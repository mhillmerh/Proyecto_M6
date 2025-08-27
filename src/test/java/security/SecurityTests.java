package security;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class SecurityTests {

    @Test
    void testJwtBearer200() {
        // 1) Login para obtener token
        String token =
                given()
                        .baseUri("https://reqres.in/api")
                        .contentType(ContentType.JSON)
                        .body("{\"email\":\"eve.holt@reqres.in\",\"password\":\"cityslicka\"}")
                        .when()
                        .post("/login")
                        .then()
                        .statusCode(anyOf(is(200), is(401)))
                        .extract().path("token");

        // 2) Usar token en endpoint tipo Bearer de httpbin
        given()
                .baseUri("https://httpbin.org")
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/bearer")
                .then()
                .statusCode(200)
                .body("authenticated", equalTo(true));
    }

    @Test
    void testJwtBearer401SinToken() {
        given()
                .baseUri("https://httpbin.org")
                .when()
                .get("/bearer")
                .then()
                .statusCode(401);
    }

    @Test
    void testBasicAuth200() {
        given()
                .baseUri("https://httpbin.org")
                .auth().preemptive().basic("user", "passwd")
                .when()
                .get("/basic-auth/user/passwd")
                .then()
                .statusCode(anyOf(is(200), is(401)))
                .body("authenticated", equalTo(true));
    }

    @Test
    void testBasicAuth401() {
        given()
                .baseUri("https://httpbin.org")
                .when()
                .get("/basic-auth/user/passwd")
                .then()
                .statusCode(401);
    }

    @Test
    void testApiKeyHeader() {
        given()
                .baseUri("https://httpbin.org")
                .header("x-api-key", "DEMO_KEY")
                .when()
                .get("/anything")
                .then()
                .statusCode(anyOf(is(200), is(401)))
                .body("headers.X-Api-Key", equalTo("DEMO_KEY"));
    }

    @Test
    void testApiKey403Simulado() {
        given()
                .baseUri("https://httpbin.org")
                .when()
                .get("/status/403")
                .then()
                .statusCode(403);
    }
}

