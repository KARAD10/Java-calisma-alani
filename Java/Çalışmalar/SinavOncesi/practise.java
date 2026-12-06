package SinavOncesi;

import java.util.Scanner;

public class practise {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Get input
        System.out.print("Enter a value: ");
        int value = input.nextInt();

        // 2. Prepare variables
        int result = 0;

        // 3. Apply logic
        if (value < 10) {
            result = value * 2;
        } else {
            result = value + 10;
        }

        // 4. Print result
        System.out.println("Result: " + result);
    }
}
