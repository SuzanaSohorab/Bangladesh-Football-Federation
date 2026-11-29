package com.example.bff_management.suzana_java.suzana_model_class;

import com.example.bff_management.User;

import java.io.Serializable;

public class President extends User implements Serializable {


    public President(String userId, String name, String email, String role, String password) {
        super(userId, name, email, role, password);
    }

    @Override
    public String toString() {
        return "President{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
