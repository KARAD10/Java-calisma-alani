package kararrrrr;
import java.util.Scanner;
public class orn4 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("sayi girrr!!: ");
        int sayi=input.nextInt();
        String n = sayi==0 ? "bu nötr": sayi<0 ? "negatif" : "bu pozitif";
        System.out.println(n);
    }
}
