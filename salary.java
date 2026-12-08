import java.util.*;

public class salary {
    public static void main(String[] args) {

        int salary;
        int bonus;
        Scanner sc = new Scanner(System.in);
        salary = sc.nextInt();

        if(salary < 10000) {
            bonus = 1000;
            salary += bonus;
        }
        else {
            bonus = 2000;
            salary += bonus;
        }

        System.out.println("The bonus of the employee = " + bonus);
        System.out.println("The total salary credited is " + salary);

        sc.close();


    }
}
