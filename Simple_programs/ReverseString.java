package Simple_programs;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        
        String temp = "";
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        for(int i = (s.length() - 1); i >= 0; i--) {
            temp = temp + s.charAt(i);
        }

        System.out.println("The Reversed String is: " + temp);
        sc.close();
    }
}
