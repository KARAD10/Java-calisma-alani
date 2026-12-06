//1'den 5'e kadar olan sayıları yazdırmak için Java'da for, while ve do-while ile yazma. Her bir döngü türü için örnek kodlar:


public class ForWhileDoWhile1to5 {
    public static void main(String[] args) {
        System.out.println("For Döngüsü:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        System.out.println("\nWhile Döngüsü:");
        int j = 1;
        while (j <= 5) {
            System.out.println(j);
            j++;
        }

        System.out.println("\nDo-While Döngüsü:");
        int k = 1;
        do {
            System.out.println(k);
            k++;
        } while (k <= 5);
    }
}
