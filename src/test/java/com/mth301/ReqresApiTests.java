package com.mth301;

import io.restassured.RestAssured;
import org.junit.BeforeClass;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReqresApiTests {

    @BeforeClass
    public static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void getPost_shouldReturn200_andCorrectBody_andFastResponse() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .time(lessThan(5000L));
    }

    @Test
    public void createPost_shouldReturn201_andEchoBody_andFastResponse() {
        String requestBody = "{\n" +
                "  \"title\": \"mth301\",\n" +
                "  \"body\": \"hello\",\n" +
                "  \"userId\": 1\n" +
                "}";

        given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("mth301"))
                .body("userId", equalTo(1))
                .body("id", notNullValue())
                .time(lessThan(5000L));
    }
}
