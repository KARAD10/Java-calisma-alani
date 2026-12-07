package metodlar;

import java.util.Scanner;

public class method5 {
    public static void main (String[]args){
        Scanner input =new Scanner(System.in);
        System.out.println("tutar gir: ");
        int tutar=input.nextInt();

        double kdvlifiyat= tutar +(tutar*0.20);


        kdvhesapla(kdvlifiyat);


    }
    static void kdvhesapla(double kdvlifiyat)
    {
        System.out.println("Kdvli sonuc: "+ kdvlifiyat);

    }
}
