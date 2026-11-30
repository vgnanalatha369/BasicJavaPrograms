package SwitchStatements;

import java.util.Scanner;

public class ProductBillCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Grocery");

        System.out.print("Enter category: ");
        int category = sc.nextInt();

        System.out.print("Enter bill amount: ");
        double amount = sc.nextDouble();

        double discount = 0;

        switch (category) {
            case 1:
                discount = amount * 10 / 100;
                break;

            case 2:
                discount = amount * 5 / 100;
                break;

            case 3:
                discount = amount * 2 / 100;
                break;

            default:
                System.out.println("Invalid category");
                return;
        }

        double finalBill = amount - discount;

        System.out.println("Discount = " + discount);
        System.out.println("Final Bill = " + finalBill);
    }
}