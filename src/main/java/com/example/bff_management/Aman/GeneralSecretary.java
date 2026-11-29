package com.example.bff_management.Aman;

public class GeneralSecretary {
    private String gsId;
    private String name;
    private String email;

    public GeneralSecretary(String gsId, String name, String email) {
        this.gsId = gsId;
        this.name = name;
        this.email = email;
    }

    public String getGsId() {
        return gsId;
    }

    public void setGsId(String gsId) {
        this.gsId = gsId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return gsId + " - " + name;
    }
}