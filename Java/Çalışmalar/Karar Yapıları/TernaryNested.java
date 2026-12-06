// Verilen bir sayının pozitif, negatif veya sıfır olduğunu kontrol eden bir Java programı.
// İç içe (nested) ternary operatörünü kullanır.

import java.util.Scanner;

public class TernaryNested {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Bir sayı giriniz: ");
        int sayi = input.nextInt();

        String sonuc = (sayi == 0)
                ? "Sayı sıfırdır: " + sayi
                : (sayi < 0)
                    ? "Sayı negatiftir: " + sayi
                    : "Sayı pozitiftir: " + sayi;

        System.out.println(sonuc);
    }
}
