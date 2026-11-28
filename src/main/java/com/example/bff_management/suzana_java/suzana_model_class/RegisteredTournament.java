
package com.example.bff_management.suzana_java.suzana_model_class;

import java.io.Serializable;

public class RegisteredTournament implements Serializable {

    private String tournamentID;
    private String teamName;
    private String venue;
    private String budgetStatus;
    private int budget;

    public RegisteredTournament(String tournamentID, String teamName,
                                String venue, String budgetStatus, int budget) {

        this.tournamentID = tournamentID;
        this.teamName = teamName;
        this.venue = venue;
        this.budgetStatus = budgetStatus;
        this.budget = budget;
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

    public String getBudgetStatus() {
        return budgetStatus;
    }

    public void setBudgetStatus(String budgetStatus) {
        this.budgetStatus = budgetStatus;
    }

    public int getBudget() {
        return budget;
    }

    public void setBudget(int budget) {
        this.budget = budget;
    }

    @Override
    public String toString() {
        return "RegisteredTournament{" +
                "tournamentID='" + tournamentID + '\'' +
                ", teamName='" + teamName + '\'' +
                ", venue='" + venue + '\'' +
                ", budgetStatus='" + budgetStatus + '\'' +
                ", budget=" + budget +
                '}';
    }
}
