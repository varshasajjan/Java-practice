package Assignment2;
import java.util.*;

public class Name {
    public static void main(String[] args) {
        
        String name;
        Scanner si = new Scanner(System.in);

        name = si.nextLine();
        System.out.println("Hey " + name + "! Good to see ya.");
        si.close();
    }    
}
