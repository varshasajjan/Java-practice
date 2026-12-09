package Assignment2;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        
        String sh = "";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter s String: ");
        String s = sc.nextLine();

        for(int i = (s.length()-1); i >= 0; i--) {
            sh = sh + s.charAt(i);
        }

        if(sh.equals(s))
            System.out.println(s + " is Palindrome.");
        else
            System.out.println(s + " is not Palindrome.");
        sc.close();
    }
}
