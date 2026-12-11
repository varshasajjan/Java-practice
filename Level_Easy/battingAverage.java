package Level_Easy;

import java.util.*;
public class battingAverage {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Who is the Batsman: ");
        String name = sc.nextLine();
        System.out.println("Enter the total number of RUNS scored across over-all innings = ");
        int runs = sc.nextInt();
        System.out.println("Enter the total number of INNINGS played = ");
        int innings = sc.nextInt();
        System.out.println("Enter the number of times Player is OUT = ");
        int notOut = sc.nextInt();

        int out = innings - notOut;
        float average = (runs * 1.0f)/out;

        System.out.println("The Batting Average of " + name + " = " + average);
        sc.close();
    }
}