package com.practice.tests;

import com.practice.api.Comment;
import com.practice.api.JsonPlaceholderClient;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class CommentsApiTest {

    private final JsonPlaceholderClient client = new JsonPlaceholderClient();

    @Test(groups = {"api"})
    public void getCommentsForPostReturnsOnlyThatPostsComments() {
        Comment[] comments = client.getCommentsForPost(1)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(Comment[].class);

        assertEquals(comments.length, 5);
        for (int i = 0; i < comments.length; i++) {
            assertEquals(comments[i].postId, 1);
        }
    }

    @Test(groups = {"api"})
    public void getCommentsForNegativeCase() {
        Comment[] comments = client.getCommentsForPost(999)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(Comment[].class);

        assertEquals(comments.length, 0);

    }
}
