package metodlar;

import java.util.Scanner;

public class method6 {

    public static void main (String[]args){

        Scanner klavye = new Scanner(System.in);
        System.out.print("Kilonuzu giriniz (kg): ");
        double kullaniciKilosu = klavye.nextDouble();
        System.out.print("Boyunuzu giriniz : ");
        double kullaniciBoyu = klavye.nextDouble();

        vucutKitleIndeksiHesapla(kullaniciKilosu, kullaniciBoyu);


}
    public static void vucutKitleIndeksiHesapla(double kilo, double boy)
    {
        double vki = kilo / (boy * boy);
        System.out.println("Vücut Kitle İndeksiniz: " + vki);
    }
}
