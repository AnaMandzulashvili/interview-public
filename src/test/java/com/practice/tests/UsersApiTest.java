package com.practice.tests;

import com.practice.api.JsonPlaceholderClient;
import com.practice.api.User;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class UsersApiTest {

    private final JsonPlaceholderClient client = new JsonPlaceholderClient();

    @Test(groups = {"api"})
    public void getUserReturnsUserOne() {
        User user = client.getUser(1)
                .then()
                .statusCode(200)
                .extract()
                .as(User.class);

        assertEquals(user.id, 1);
        assertEquals(user.username, "Bret");
    }

    @Test(groups = {"api"})
    public void getUserNegativeCase () {
        client.getUser(999)
                .then().log().all()
                .statusCode(404);
    }
}
