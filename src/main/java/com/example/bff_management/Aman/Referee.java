package com.example.bff_management.Aman;

public class Referee {
    private String refereeId;
    private String name;
    private String badgeLevel;

    public Referee(String refereeId, String name, String badgeLevel) {
        this.refereeId = refereeId;
        this.name = name;
        this.badgeLevel = badgeLevel;
    }

    public String getRefereeId() {
        return refereeId;
    }

    public void setRefereeId(String refereeId) {
        this.refereeId = refereeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBadgeLevel() {
        return badgeLevel;
    }

    public void setBadgeLevel(String badgeLevel) {
        this.badgeLevel = badgeLevel;
    }

    @Override
    public String toString() {
        return refereeId + " - " + name;
    }
}