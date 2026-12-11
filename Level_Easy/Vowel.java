package Level_Easy;

import java.util.Scanner;

public class Vowel {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().trim().charAt(0);
        System.out.println();

        if(ch == 'a' || ch == 'i' || ch == 'e' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println("The character '" + ch + "' is a Vowel");
        }
        else if((ch >= 0 && ch <=64) || (ch >= 91 && ch <= 96) || (ch >= 123 && ch <=127)) {
            System.out.println("The Character '" + ch + "' is a Number or Special Character.");
        }
        else {
            System.out.println("The character '" + ch + "' is a Consonant");
        }
        sc.close();
    }
}
