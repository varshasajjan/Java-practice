package Assignment2;
import java.util.*;

public class evenOdd {
    public static void main(String[] args) {
        
        int num;
        Scanner si = new Scanner(System.in);
        num = si.nextInt();

        if(num % 2 == 0)
            System.out.println("The given number " + num + " is EVEN Number.");
        else
            System.out.println("The given number " + num + " is ODD Number.");

        si.close();
    }    
}
