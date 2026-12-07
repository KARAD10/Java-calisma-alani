package sinavahazirlik;

import java.util.Scanner;

public class orn1 {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Lütfen ücret giriniz: ");
        double ucret = input.nextDouble();

        if (ucret < 300 && 0<ucret) {
            double tutar = ucret + 50;
            System.out.println("Toplam tutar: " +  tutar + " TL");
        }

        else if (ucret >= 300 && ucret <=1000)
        {
            System.out.println("Toplam tutar: " +  ucret + " TL");
        }

        else if (ucret > 1000)
        {
            double tutar = ucret - (ucret * 0.10) ;
            System.out.println("Toplam tutar: " +  tutar + " TL");
        }
        else {
            System.out.println("Hatalı giriş yaptınız. Lütfen geçerli değerler giriniz.");
        }

    }
}
