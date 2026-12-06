// bir e ticaret sitesi, müşterilerine sepet tutarına göre kargo ve indirim kampanyası uygulamaktadır.
// sepet tutarı 300tl'nin altında ise kargo ücreti 50tl eklenir.
// sepet tutarı 300tl ve üzeri ise kargo ücreti ücretsizdir
// sepet tutarı 1000tl ve üzeri ise kargo ücretsizdir ve ayrıca sepet tutarı üzerinden %10 indirim uygulanır.
// verilen double SepetTutari = 1200.0 değişkenine göre müşterinin ödeyeceği toplam tutarı hesaplayınız ve ekrana yazdırınız.
// kullanıcıdan sepet tutarı hakkında veri alınız. Scanner input = new Scanner(System.in);


package SinavOncesi;

import java.util.Scanner;
public class ticaretsitesi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Sepet Tutarını Giriniz: ");
        double SepetTutari = input.nextDouble();

        double kargoUcreti = 0.0;
        double indirim = 0.0;

        if (SepetTutari < 300) {
            kargoUcreti = 50.0;
        } else if (SepetTutari >= 1000) {
            indirim = SepetTutari * 0.10; // %10 indirim
        }

        double toplamTutar = SepetTutari + kargoUcreti - indirim;

        System.out.println("Sepet Tutarı: " + SepetTutari + " TL");
        System.out.println("Kargo Ücreti: " + kargoUcreti + " TL");
        System.out.println("İndirim: " + indirim + " TL");
        System.out.println("Toplam Ödenecek Tutar: " + toplamTutar + " TL");
    }
}