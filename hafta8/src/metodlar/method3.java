package metodlar;

import java.util.Scanner;

public class method3 {
    public static void main (String[]args){
        Scanner input =new Scanner(System.in);
        System.out.println("isim: ");
        String name=input.next();
        String saat=("12.30");


        dude(name, saat);

    }
    static void dude(String name, String saat)
    {
        System.out.printf("kullanici adi:  %s\n", name);
        System.out.println("giris yaptığı saat: " + saat);





    }
}
