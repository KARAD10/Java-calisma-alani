// kullanıcıdan 0 ile 2100 arasında bir yıl bilgisi alınız. Bu yılın hangi yüzyıla ait olduğunu ekrana yazdırınız. Örn: 2024 yılı 21. yüzyıldır.

package SinavOncesi;

import java.util.Scanner;
public class kacinciyuzyil {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Yıl Giriniz (0-2100): ");
        int yil = input.nextInt();

        if (yil < 0 || yil > 2100) {
            System.out.println("Lütfen 0 ile 2100 arasında bir yıl giriniz.");
        } else {
            int yuzyil = (yil + 99) / 100; // Yüzyıl hesaplama
            System.out.println(yil + " yılı " + yuzyil + ". yüzyıldır.");
        }
    }
}

