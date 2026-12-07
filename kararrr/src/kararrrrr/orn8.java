package kararrrrr;
import java.util.Scanner;
public class orn8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("NOTUNU GIR!!: ");
        int not = input.nextInt();

        String n = not >= 90 ? "AA" : not >= 70 ? "BB" : not >= 50 ? "CC" : not >= 30 ? "DD" : "FF";
        ;
        System.out.println(n);
    }
}