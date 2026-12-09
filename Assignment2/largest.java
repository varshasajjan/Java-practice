package Assignment2;
import java.util.*;

public class largest {
    public static void main(String[] args) {
        
        Scanner tuff = new Scanner(System.in);
        System.out.println("Enter a value: ");
        int a = tuff.nextInt();
        System.out.println("Enter a value: ");
        int b = tuff.nextInt();

        if(a == b)
            System.out.println("Both digits are Equal");
        else if(a > b)
            System.out.println(a + " is the Largest number.");
        else
            System.out.println(b + " is the Largest number.");
        tuff.close();
    }    
}
