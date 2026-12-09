import java.util.Arrays;

public class ref {
    public static void main(String[] args) {
        
        int a = 10;
        int b = 0;

        b = a;
        b = 30;

        System.out.println("The updated value is 'a' = " + a);
        System.out.println("The updated value of 'b' = " + b);

        int[] c = {10, 20, 30, 40};
        int[] d = c;
        d = new int[] {50, 60, 70, 80};
        int[] e = c;
        e[2] = 99;
        d[3] = 90;

        System.out.println();
        System.out.println();
        System.out.println("The updated value of d = " + Arrays.toString(d));
        System.out.println("The updated value of e = " + Arrays.toString(e));
        System.out.println("The updated value of c = " + Arrays.toString(c));
    }
} 