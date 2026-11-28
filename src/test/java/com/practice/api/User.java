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
}
