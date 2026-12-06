public class start
{
    public static void main(String[] args)
    {
        System.out.println("Hello World");
    }
}

// System.out.println = ln writes to a column and then moves to the next line, while print writes to a column but does not move to the next line.

// /n means new line, so if you want to write something in the next line you can use /n.

// /, /t, /b, /r are escape sequences that can be used in strings to represent special characters.
// /t is a tab, /b is a backspace, /r is a carriage return, and / is used to escape special characters in strings.

// int number; // only declares a variable of type int, but does not assign a value to it. The variable can be assigned a value later in the code.
// number = 0; // the value 0 is assigned to the variable number after it has been declared. This is an example of variable assignment in Java.

// ternary operator is a shorthand way of writing an if-else statement. It takes three operands: a condition, a value to return if the condition is true, and a value to return if the condition is false. The syntax is: condition ? valueIfTrue : valueIfFalse;
int b = (a == 0) ? 1 : 0; // if a is equal to 0, then b will be assigned the value 1, otherwise b will be assigned the value 0.

String kayitlisifre="1234"; // this line declares a string variable named kayitlisifre and assigns it the value "1234". The variable can be used later in the code to store or manipulate the password.
String girilensifre=(kayitlisifre == "1234") ? "Giriş Başarılı" : "Giriş Başarısız"; // this line uses the ternary operator to check if the value of kayitlisifre is equal to "1234". If it is, then girilensifre will be assigned the value "Giriş Başarılı", otherwise it will be assigned the value "Giriş Başarısız".

// if else version:

if (kayitlisifre == "1234") {
    girilensifre = "Giriş Başarılı";
} else {
    girilensifre = "Giriş Başarısız";
}

//or,

if (kayitlisifre==girilensifre) {
    System.out.println("Giriş Başarılı");
} else {
    System.out.println("Giriş Başarısız");
}

// to take data from the user, you can use the Scanner class in Java. Here is an example:
Scanner input = new Scanner(System.in); // create a Scanner object to read input from the user
// prompt the user to enter a password
System.out.print("Lütfen şifrenizi giriniz: ");
String userInput = input.nextLine(); // read the user's input as a string

// you can also read other types of data from the user, such as integers and doubles. Here is an example:niz: ");
input a = input.nextInt(); // read the user's input as an integer
double b = input.nextDouble(); // read the user's input as a double
String s = input.nextLine(); // read the user's input as a string (up to the first whitespace)

//to calculate the sum of exam scores, you can use a loop to iterate through the scores and add them together. Here is an example:
int sum = 0; // initialize a variable to hold the sum of the scores
for (int i = 0; i < numberOfScores; i++) { // loop through the scores
    sum += scores[i]; // add each score to the sum
}
System.out.println("Toplam puan: " + sum);

//the full actual code for the above example would look like this:
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // create a Scanner object to read input from the user
        System.out.print("Kaç sınav puanı gireceksiniz? ");
        int numberOfScores = input.nextInt(); // read the number of scores from the user
        int[] scores = new int[numberOfScores]; // create an array to hold the scores
        for (int i = 0; i < numberOfScores; i++) { // loop through the number of scores
            System.out.print("Sınav puanını giriniz: ");
            scores[i] = input.nextInt(); // read each score from the user and store it in the array
        }
        int sum = 0; // initialize a variable to hold the sum of the scores
        for (int i = 0; i < numberOfScores; i++) { // loop through the scores
            sum += scores[i]; // add each score to the sum
        }
        System.out.println("Toplam puan: " + sum); // print the total score
    }
}

// ternary: string result = (condition) ? "True" : "False"; // if condition is true, result will be "True", otherwise it will be "False".
// if-else: if (condition) { result = "True"; } else { result = "False"; } // if condition is true, result will be "True", otherwise it will be "False".
// switch-case: switch (variable / condition) { case value1: result = "Value 1"; break; case value2: result = "Value 2"; break; default: result = "Default"; } // if variable is equal to value1, result will be "Value 1", if variable is equal to value2, result will be "Value 2", otherwise result will be "Default".