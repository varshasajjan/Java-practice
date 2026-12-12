// This program is written to take any month of the year as input and calculate the number of days Sharon can go out if only allowed on even days.
package Level_Easy;

import java.util.Scanner;

public class Outing {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the month where Sharon has to go out: ");
        String month = sc.nextLine();
        System.out.println();
        System.out.print("Enter the date when Sharon has to go out: ");
        int day = sc.nextInt();
        System.out.println();

        if(month == "Febraury") {
            if(day <= 28 && day % 2 == 0)
                System.out.println("Sharon can go out with his pals on" + day + " of " + month);
        }
        else if(day <= 30 && day % 2 == 0)
            System.out.println("Sharon can go out with his pals on " + day + " of " + month);
        else if(day > 31)
            System.out.println("You have entered Invalid date.");
        else
            System.out.println("Sharon cannot go out on this day.");
        sc.close();

    }
}
