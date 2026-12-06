// kullanıcıdan alınan 4 notu sırayla ekrna yazdıran ve bu notların ortalamasını bulan Java programı. Bu işlemi for, while ve do-while döngüleri kullanarak yapınız.

public class ForWhileDoWhilenotes {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int[] notlar = new int[4];
        int toplam = 0;

        // For Döngüsü ile notları alma ve ekrana yazdırma
        System.out.println("For Döngüsü:");
        for (int i = 0; i < notlar.length; i++) {
            System.out.print((i + 1) + ". notu giriniz: ");
            notlar[i] = scanner.nextInt();
            toplam += notlar[i];
            System.out.println((i + 1) + ". not: " + notlar[i]);
        }
        System.out.println("Ortalama: " + (toplam / (double) notlar.length));

        // While Döngüsü ile notları alma ve ekrana yazdırma
        toplam = 0;
        int j = 0;
        System.out.println("While Döngüsü:");
        while (j < notlar.length) {
            System.out.print((j + 1) + ". notu giriniz: ");
            notlar[j] = scanner.nextInt();
            toplam += notlar[j];
            System.out.println((j + 1) + ". not: " + notlar[j]);
            j++;
        }
        System.out.println("Ortalama: " + (toplam / (double) notlar.length));

        // Do-While Döngüsü ile notları alma ve ekrana yazdırma
        toplam = 0;
        int k = 0;
        System.out.println("Do-While Döngüsü:");
        do {
            System.out.print((k + 1) + ". notu giriniz: ");
            notlar[k] = scanner.nextInt();
            toplam += notlar[k];
            System.out.println((k + 1) + ". not: " + notlar[k]);
            k++;
        } while (k < notlar.length);
        System.out.println("Ortalama: " + (toplam / (double) notlar.length));
    }
}
