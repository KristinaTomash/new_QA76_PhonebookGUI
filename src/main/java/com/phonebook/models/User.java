package com.phonebook.models;

public class User {
    private String email;
    private String password;
//setterы для обоих полей, но должны возвращать самого User
    public User setEmail(String email) {
        this.email = email;
        return this;
    }

    public User setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}