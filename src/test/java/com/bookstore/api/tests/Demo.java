package com.bookstore.api.tests;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;

public class Demo {
    @Test
    public void testGetBooks() {
        RestAssured.baseURI = "https://bookstore.demoqa.com";

        given()
                .when()
                .get("/BookStore/v1/Books")
                .then()
                .statusCode(200)
                .body("books.size()", greaterThan(0));
    }
}
