package com.auto.model;

public class UserModel {
    private String username;
    private String password;

    public UserModel(String userName, String password) {
        this.username = userName;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
