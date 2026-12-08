import java.util.*;

public class prime {
    public static void main(String[] args) {

        int num;
        int count = 0;

        Scanner man = new Scanner(System.in);
        num = man.nextInt();

        if(num > 1) {

            for(int i = 2; i < num; i++) {

                if(num % i == 0)
                    count++;
            }
        }

        if(count == 0)
            System.out.println("The given number " + num + " is a Prime number");
        else
            System.out.println("The given number " + num + " is a Composite number");

        man.close();
    }
}
