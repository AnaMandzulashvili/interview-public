package com.practice.api;

import com.practice.config.Config;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

/**
 * One method per endpoint. The client never asserts: assertions live in tests.
 * API docs: https://jsonplaceholder.typicode.com/guide/
 */
public class JsonPlaceholderClient {

    private final RequestSpecification spec;

    public JsonPlaceholderClient() {
        spec = new RequestSpecBuilder()
                .setBaseUri(Config.apiUrl())
                .setContentType(ContentType.JSON)
                .build();
    }

    /** GET /users/{id}: one user. */
    public Response getUser(int id) {
        return given().spec(spec)
                .pathParam("id", id).log().all()
                .when().get("/users/{id}");
    }

    /** All comments that belong to one post. */
    public Response getCommentsForPost(int postId) {
        return given().spec(spec).log().all().queryParam("postId",postId)
                .when()
                .get("/comments");
    }

    /** Todos of one user, filtered by status. */
    public Response getTodos(int userId, boolean completed) {
        return given().spec(spec)
                .queryParam("userId", userId)
                .queryParam("completed", completed)
                .when().get("/todos");
    }
}
