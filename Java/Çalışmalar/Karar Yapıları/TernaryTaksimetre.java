//Gidilen mesafe ve ödenen ücretin hesaplanması, taksimetre km başına 13.20tl tutmaktadır, minimum ödenecek tutar 100tl'dir, 100tl altındaki ücretlerde yine 100tl alınacaktır, açılış ücreti 50tl'dir. Ternary operatörünü kullanınız.

import java.util.Scanner;

public class TernaryTaksimetre {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen gidilen mesafeyi giriniz (km): ");
        double mesafe = input.nextDouble();

        double odenenTutar = (mesafe > 0) ? ((mesafe * 13.20) + 50) : 0;
        double sonuc = (odenenTutar < 100) ? 100 : odenenTutar;

        System.out.println("Ödenecek tutar: " + sonuc + " TL");
    }
}