package com.example.bff_management.suzana_java.suzana_model_class;

import java.io.Serializable;

public class Budget implements Serializable {
    private String budgetId,tournamentId;
    private int budgetAllocation;

    public Budget(String budgetId, String tournamentId, int budgetAllocation) {
        this.budgetId = budgetId;
        this.tournamentId = tournamentId;
        this.budgetAllocation = budgetAllocation;
    }

    public String getBudgetId() {
        return budgetId;
    }

    public void setBudgetId(String budgetId) {
        this.budgetId = budgetId;
    }

    public String getTournamentId() {
        return tournamentId;
    }

    public void setTournamentId(String tournamentId) {
        this.tournamentId = tournamentId;
    }

    public int getBudgetAllocation() {
        return budgetAllocation;
    }

    public void setBudgetAllocation(int budgetAllocation) {
        this.budgetAllocation = budgetAllocation;
    }

    @Override
    public String toString() {
        return "Budget{" +
                "budgetId='" + budgetId + '\'' +
                ", tournamentId='" + tournamentId + '\'' +
                ", budgetAllocation=" + budgetAllocation +
                '}';
    }
}
