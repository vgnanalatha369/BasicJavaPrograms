package Number-BasedPrograms;

import java.util.Scanner;

public class LCMCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int x = Math.abs(a);
        int y = Math.abs(b);

        int p = x;
        int q = y;

        while (q != 0) {
            int temp = q;
            q = p % q;
            p = temp;
        }

        if (x == 0 || y == 0) {
            System.out.println("LCM = 0");
        } else {
            int lcm = (x / p) * y;
            System.out.println("LCM = " + lcm);
        }
    }
}
