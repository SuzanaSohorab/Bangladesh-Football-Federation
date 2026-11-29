package com.example.bff_management.suzana_java.suzana_model_class;

import com.example.bff_management.User;

public class Treasurer extends User {
    public Treasurer(String userId, String name, String email, String role, String password) {
        super(userId, name, email, role, password);
    }

    @Override
    public String toString() {
        return "Treasurer{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
