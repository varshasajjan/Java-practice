package Assignment1;
import java.util.*;

public class leap {
    public static void main(String[] args) {
        
        int year;
        Scanner sc = new Scanner(System.in);
        year = sc.nextInt();

        if(year % 4 == 0)
            System.out.println("The year " + year + " is a LEAP YEAR.");
        else
            System.out.println("The year " + year + " is not a LEAP YEAR.");

        sc.close();
    }    
}
