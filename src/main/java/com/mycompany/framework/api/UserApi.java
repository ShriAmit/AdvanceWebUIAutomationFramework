package com.mycompany.framework.api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi extends BaseRequest {

    public Response createUser(Object payload) {
        return given()
                .spec(requestSpec)
                .body(payload)
                .when()
                .post("/users")
                .then()
                .extract()
                .response();
    }

    public Response getUserById(String id) {
        return given()
                .spec(requestSpec)
                .when()
                .get("/users/" + id)
                .then()
                .extract()
                .response();
    }
}
