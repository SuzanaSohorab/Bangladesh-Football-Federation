
package com.example.bff_management.suzana_java.suzana_model_class;

import java.io.Serializable;

public class RegisteredTournament implements Serializable {

    private String tournamentID;
    private String teamName;
    private String venue;
    private String status;

    public RegisteredTournament(String tournamentID, String teamName, String venue, String status) {
        this.tournamentID = tournamentID;
        this.teamName = teamName;
        this.venue = venue;
        this.status = status;
    }

    public String getTournamentID() {
        return tournamentID;
    }

    public void setTournamentID(String tournamentID) {
        this.tournamentID = tournamentID;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "RegisteredTournament{" +
                "tournamentID='" + tournamentID + '\'' +
                ", teamName='" + teamName + '\'' +
                ", venue='" + venue + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}



