package com.pom;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Tests_POST {

    @Test(priority == 1)
    public void testCreateUser_POST() {
        Response response = given()
                .baseUri("https://reqres.in")
                .contentType(ContentType.JSON)
                .body("{\"name\":\"Sravani\",\"job\":\"Software Engineer\"}")
                .log().all()
        .when()
                .post("/api/users")
        .then()
                .log().all()
                .statusCode(401)
                .extract().response();

        System.out.println(response.asPrettyString());
    }

    @Test(priority == 2)
    public void testUpdateUser_PUT() {
        Response response = given()
                .baseUri("https://reqres.in")
                .contentType(ContentType.JSON)
                .body("{\"name\":\"Sravani\",\"job\":\"Engineer\"}")
                .log().all()
        .when()
                .put("/api/users/2")
        .then()
                .log().all()
                .statusCode(401)
                .extract().response();

        System.out.println(response.asPrettyString());
    }

    @Test(priority == 3)
    public void testPartialUpdateUser_PATCH() {
        Response response = given()
                .baseUri("https://reqres.in")
                .contentType(ContentType.JSON)
                .body("{\"name\":\"Sravani\",\"job\":\"Guduru\"}")
                .log().all()
        .when()
                .patch("/api/users/2")
        .then()
                .log().all()
                .statusCode(401)
                .extract().response();

        System.out.println(response.asPrettyString());
    }

    @Test(priority == 4)
    public void testDeleteUser_DELETE() {
        given()
                .baseUri("https://reqres.in")
                .log().all()
        .when()
                .delete("/api/users/2")
        .then()
                .log().all()
                .statusCode(401);
    }
}
