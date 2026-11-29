package com.example.bff_management.Aman;

import java.time.LocalDate;
import java.util.ArrayList;

public class AmanData {
    public static GeneralSecretary currentGs = new GeneralSecretary("GS-1", "Aman", "aman@bff.org");
    public static Referee currentReferee = new Referee("REF-1", "com.example.bff_management.Aman Referee", "FIFA");

    public static ArrayList<Team> teamList = new ArrayList<>();
    public static ArrayList<Notice> noticeList = new ArrayList<>();
    public static ArrayList<Match> matchList = new ArrayList<>();

    static {
        teamList.add(new Team("T-1", "Dhaka Abahani", "Dhaka", "Registered"));
        teamList.add(new Team("T-2", "Mohammedan SC", "Dhaka", "Registered"));

        noticeList.add(new Notice("N-1", "BPL Kickoff", "League starts next week.", LocalDate.now()));

        matchList.add(new Match("M-1", "REF-1", LocalDate.now(), "League",
                "Dhaka Abahani", "Mohammedan SC", 0, 0, "Scheduled"));
        matchList.add(new Match("M-2", "REF-1", LocalDate.now().plusDays(2), "Cup",
                "Bashundhara Kings", "Dhaka Abahani", 1, 0, "Scheduled"));
    }
}