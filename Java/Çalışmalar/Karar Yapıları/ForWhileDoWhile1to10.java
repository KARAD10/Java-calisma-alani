// 1'den 10'a kadar olan çift sayıları yazdırmak için Java'da for, while ve do-while ile yazma. Her bir döngü türü için örnek kodlar:


public class ForWhileDoWhile1to10 {
    public static void main(String[] args) {
        System.out.println("For Döngüsü:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        System.out.println("\nWhile Döngüsü:");
        int j = 1;
        while (j <= 10) {
            if (j % 2 == 0) {
                System.out.println(j);
            }
            j++;
        }

        System.out.println("\nDo-While Döngüsü:");
        int k = 1;
        do {
            if (k % 2 == 0) {
                System.out.println(k);
            }
            k++;
        } while (k <= 10);
    }
}
