package com.pluralsight;

import java.util.Scanner;

public class HighScore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input score (ex: Home:Visitor|21:9)");
        String score = scanner.nextLine();

        String[] scoreSplit = score.split("\\|");
        String[] teams = scoreSplit[0].split(":");
        String[] scores = scoreSplit[1].split(":");
        String team1 = teams[0];
        String team2 = teams[1];
        int teamOneScore = Integer.parseInt(scores[0]);
        int teamTwoScore = Integer.parseInt(scores[1]);

        if (teamOneScore > teamTwoScore) {
            System.out.println("Winner: " + team1);
        }
        else if (teamTwoScore > teamOneScore){
            System.out.println("Winner: " + team2);
        }
        else {
            System.out.println("Both teams tied");
        }
    }
}