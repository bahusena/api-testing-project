package com.sena;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.Test;
import static io.restassured.RestAssured.*;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void testGetRequest() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()
            .when()
            .get("/posts/1")
            .then()
            .statusCode(200);
    }

    @Test
    public void testPostRequest() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        String bodyData = "{ \"title\": \"Arwen Test\", \"body\": \"Hello\", \"userId\": 1 }";

        given()
            .contentType(ContentType.JSON)
            .body(bodyData)
            .when()
            .post("/posts")
            .then()
            .statusCode(201);
    }

    @Test
    public void testResponseTime() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        long time =
            given()
                .when()
                .get("/posts/1")
                .time();

        System.out.println("Response time: " + time + " ms");

        assertTrue(time < 2000); // 2 saniyeden kısa olmalı
    }
}