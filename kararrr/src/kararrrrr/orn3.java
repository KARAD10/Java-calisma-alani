package kararrrrr;
import java.util.Scanner;
public class orn3 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("sınav notu: ");
        int not=input.nextInt();

        if (not>=0 && not<101){
            String sinav= (not>=50) ? "geçti. notu: "+ not : "kaldı. notu: "+ not;
            System.out.println(sinav);
        }
        else
        {
            System.out.println("geçersiz not.");
        }
    }
}
