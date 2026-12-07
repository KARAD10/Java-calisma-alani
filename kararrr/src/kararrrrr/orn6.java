package kararrrrr;
import java.util.Scanner;
public class orn6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen mesafeyi giriniz (km): ");
        double mesafe = input.nextDouble();
        System.out.print("Lütfen yaşınızı giriniz: ");
        int yas = input.nextInt();
        System.out.print("Lütfen yolculuk tipini giriniz (1: Tek yön, 2: Gidiş-dönüş): ");
        int yolculukTipi = input.nextInt();

        double biletUcreti = mesafe * 0.10;
        double indirimliUcret = (yas < 12) ? biletUcreti * 0.5 : (yas <= 24) ? biletUcreti * 0.9 : (yas > 65) ? biletUcreti * 0.7 : biletUcreti;
        double toplamUcret = (yolculukTipi == 2) ? indirimliUcret * 2 * 0.8 : indirimliUcret;

        String sonuc = (mesafe > 0 && yas > 0 && (yolculukTipi == 1 || yolculukTipi == 2)) ? "Toplam bilet ücreti: " + toplamUcret + " TL" : "Hatalı giriş.";
        System.out.println(sonuc);
    }
}