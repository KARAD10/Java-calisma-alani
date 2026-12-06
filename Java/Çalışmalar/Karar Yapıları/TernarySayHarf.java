// Bir öğrencinin notuna göre harf notunu belirleyen bir Java programı yazınız. (örn. 90 ve üzeri AA, 80-89 BB, 70-79 CC, 60-69 DD, 0-59 FF) Ternary operatörünü kullanınız.

import java.util.Scanner;

public class TernarySayHarf {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) { // Scanner nesnesini try-with-resources ile kullanarak otomatik kapatma
            System.out.println("Notunuzu giriniz: ");
            int not = input.nextInt();
            String harfNotu = not >= 90 ? "AA" : not >= 80 ? "BB" : not >= 70 ? "CC" : not >= 60 ? "DD" : "FF";
            System.out.println("Harf notu: " + harfNotu);
        }
    }
}
