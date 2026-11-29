package com.example.bff_management.Aman;

public class Team {
    private String teamId;
    private String teamName;
    private String clubInfo;
    private String status;

    public Team(String teamId, String teamName, String clubInfo, String status) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.clubInfo = clubInfo;
        this.status = status;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getClubInfo() {
        return clubInfo;
    }

    public void setClubInfo(String clubInfo) {
        this.clubInfo = clubInfo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return teamId + " - " + teamName;
    }
}