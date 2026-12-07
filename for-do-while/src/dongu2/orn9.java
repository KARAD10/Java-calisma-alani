package dongu2;

public class orn9 {
        public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int[] notlar = new int[4];
        int toplam = 0;

        // For Döngüsü
        System.out.println("For Döngüsü:");
        for (int i = 0; i < notlar.length; i++) {
            System.out.print((i + 1) + ". Notu giriniz: ");
            notlar[i] = scanner.nextInt();
            toplam += notlar[i];
            System.out.println((i + 1) + ". Not: " + notlar[i]);

        }
            System.out.println("Ortalama: " + (toplam / (double) notlar.length));


        // While Döngüsü
        toplam = 0;
        int j = 0;
        System.out.println("While Döngüsü:");
        while (j < notlar.length) {
            System.out.print((j + 1) + ". Notu giriniz: ");
            notlar[j] = scanner.nextInt();
            toplam += notlar[j];
            System.out.println((j + 1) + ". Not: " + notlar[j]);
            j++;
        }
        System.out.println("Ortalama: " + (toplam / (double) notlar.length));

        // Do-While Döngüsü
        toplam = 0;
        int k = 0;
        System.out.println("Do-While Döngüsü:");
        do {
            System.out.print((k + 1) + ". Notu giriniz: ");
            notlar[k] = scanner.nextInt();
            toplam += notlar[k];
            System.out.println((k + 1) + ". Not: " + notlar[k]);
            k++;
        } while (k < notlar.length);
        System.out.println("Ortalama: " + (toplam / (double) notlar.length));
    }


}
