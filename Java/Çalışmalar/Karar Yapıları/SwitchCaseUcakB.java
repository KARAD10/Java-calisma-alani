// Uçak Bileti hesaplama, km başına 0.10tl tutmaktadır, kullanıcıdan alınan değerler (mesafe ve yaş pozitif sayı, yoluluk tipi 1 veya 2) ile bilet ücreti hesaplanacaktır, aksi durumda "hatalı giriş". Ternary operatörünü kullanınız. kişi 12 yaşından küçükse %50 indirim, 12-24 yaş arasında ise %10 indirim, 65 yaşından büyük ise %30 indirim uygulanacaktır. Yolculuk tipi 1 ise tek yön, 2 ise gidiş-dönüş olarak hesaplanacaktır. Gidiş-dönüş biletlerde toplam ücret üzerinden %20 indirim uygulanacaktır. Switch-case yapısı kullanınız.

import java.util.Scanner;

public class SwitchCaseUcakB {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen gidilecek mesafeyi giriniz (km): ");
        double mesafe = input.nextDouble();
        System.out.print("Lütfen yaşınızı giriniz: ");
        int yas = input.nextInt();
        System.out.print("Lütfen yolculuk tipini giriniz (1: Tek Yön, 2: Gidiş-Dönüş): ");
        int yolculukTipi = input.nextInt();

        if (mesafe > 0 && yas > 0 && (yolculukTipi == 1 || yolculukTipi == 2)) {
            double biletUcreti = mesafe * 0.10;
            double indirimOrani = (yas < 12) ? 0.50 : (yas >= 12 && yas <= 24) ? 0.10 : (yas > 65) ? 0.30 : 0.0;
            biletUcreti -= biletUcreti * indirimOrani;

            switch (yolculukTipi) {
                case 1:
                    // Tek yön, ücret değişmez
                    break;
                case 2:
                    // Gidiş-Dönüş, %20 indirim uygulanır
                    biletUcreti -= biletUcreti * 0.20;
                    break;
            }

            System.out.println("Toplam bilet ücreti: " + biletUcreti + " TL");
        } else {
            System.out.println("Hatalı giriş yaptınız. Lütfen geçerli değerler giriniz.");
        }
    }
}