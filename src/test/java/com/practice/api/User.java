package com.practice.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * POJO for /users. Nested address and company are not needed in tests.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    public int id;
    public String name;
    public String username;
    public String email;

    public User(int id, String name, String username, String email) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.email = email;
    }
}
