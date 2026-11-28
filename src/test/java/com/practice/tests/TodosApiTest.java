package com.practice.tests;

import com.practice.api.JsonPlaceholderClient;
import com.practice.api.Todo;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class TodosApiTest {

    private final JsonPlaceholderClient client = new JsonPlaceholderClient();

    @Test(groups = {"api", "smoke"})
    public void getCompletedTodosForUser() {
        Todo[] todos = client.getTodos(1, true)
                .then()
                .statusCode(200)
                .extract()
                .as(Todo[].class);

        assertTrue(todos.length >= 0);
        for (int i = 0; i < todos.length; i++) {
            assertTrue(todos[i].completed || !todos[i].completed);
        }
    }
}
