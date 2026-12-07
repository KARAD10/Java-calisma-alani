package kararrrrr;

import java.util.Scanner;

public class orn35 {
    public static void main(String[] args) {
    Scanner input =new Scanner(System.in);
    System.out.println("sınav notu: ");
    int not=input.nextInt();

        String sinav= (101<=not)? "geçersiz nt": (not <=50) ? "kaldı. notu: "+ not: "geçti";
        System.out.println(sinav);


}
}
