import java.util.Scanner;

public class Start {
    public static void main(String[] args) {
        // Hello World
        System.out.println("Hello World");

        // print() vs println()
        System.out.print("This line stays on the same line. ");
        System.out.println("This line moves to the next line.");

        // Escape sequences in strings
        System.out.println("Line 1\nLine 2");
        System.out.println("Tab\tspace");

        // Variables
        int number;
        number = 0;
        System.out.println("number = " + number);

        // Ternary operator
        int a = 5;
        int b = (a == 0) ? 1 : 0;
        System.out.println("b = " + b);

        // Compare strings with .equals(), not ==
        String kayitliSifre = "1234";
        String girilenSifre = kayitliSifre.equals("1234") ? "Giriş Başarılı" : "Giriş Başarısız";
        System.out.println("Ternary result: " + girilenSifre);

        // if-else version
        if (kayitliSifre.equals("1234")) {
            girilenSifre = "Giriş Başarılı";
        } else {
            girilenSifre = "Giriş Başarısız";
        }
        System.out.println("If/else result: " + girilenSifre);

        // User input with Scanner
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen şifrenizi giriniz: ");
        String userInput = input.nextLine();
        System.out.println("Girdiğiniz şifre: " + userInput);

        // Example: calculating total exam score
        System.out.print("Kaç sınav puanı gireceksiniz? ");
        int numberOfScores = input.nextInt();
        int[] scores = new int[numberOfScores];

        int sum = 0;
        for (int i = 0; i < numberOfScores; i++) {
            System.out.print("Sınav puanını giriniz: ");
            scores[i] = input.nextInt();
            sum += scores[i];
        }

        System.out.println("Toplam puan: " + sum);
        input.close();
    }
}

// Old notes kept as learning reminders:
// - System.out.println() writes text and then moves to the next line.
// - System.out.print() writes text without moving to the next line.
// - \n means new line, \t means tab, \b means backspace, \r means carriage return.
// - int number; only declares a variable. number = 0; assigns a value.
// - Ternary operator syntax: condition ? valueIfTrue : valueIfFalse;
// - Example: int b = (a == 0) ? 1 : 0;
// - String kayitliSifre = "1234"; // password stored as a string
// - To compare strings, use kayitliSifre.equals("1234") instead of ==.
// - if (condition) { ... } else { ... } is the normal if/else structure.
// - Scanner input = new Scanner(System.in); // used to read user input
// - input.nextInt(); reads an integer
// - input.nextDouble(); reads a double
// - input.nextLine(); reads a string
// - For loops are used for repeated work: for (int i = 0; i < length; i++) { ... }
// - Example for exam scores:
//   int sum = 0;
//   for (int i = 0; i < numberOfScores; i++) {
//       sum += scores[i];
//   }

// Notes:
// - System.out.println() prints on a new line.
// - System.out.print() prints without moving to the next line.
// - \n means new line, \t means tab.
// - Ternary: condition ? valueIfTrue : valueIfFalse;
// - For strings, use .equals() instead of ==.
// - Scanner is used to read input from the user.
// - ternary: string result = (condition) ? "True" : "False"; // if condition is true, result will be "True", otherwise it will be "False".
// - if-else: if (condition) { result = "True"; } else { result = "False"; } // if condition is true, result will be "True", otherwise it will be "False".
// - switch-case: switch (variable / condition) { case value1: result = "Value 1"; break; case value2: result = "Value 2"; break; default: result = "Default"; } // if variable is equal to value1, result will be "Value 1", if variable is equal to value2, result will be "Value 2", otherwise result will be "Default".