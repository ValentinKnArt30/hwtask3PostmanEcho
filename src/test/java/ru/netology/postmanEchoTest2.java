package ru.netology;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class postmanEchoTest2 {
    @Test
    public void testPostRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("text/plain; charset=UTF-8")
                .body("данные на русском")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo("данные на русском"));
    }
}
