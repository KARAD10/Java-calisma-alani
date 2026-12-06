// 1'den 10'a kadar olan tek sayıların karesini ekrana yazdıran bir Java programı yazınız. Bu işlemi for, while ve do-while döngüleri kullanarak yapınız.

public class ForWhileDoWhilesquare {
    public static void main(String[] args) {
        System.out.println("For Döngüsü:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) {
                System.out.println(i + " sayısının karesi: " + (i * i));
            }
        }

        System.out.println("While Döngüsü:");
        int j = 1;
        while (j <= 10) {
            if (j % 2 != 0) {
                System.out.println(j + " sayısının karesi: " + (j * j));
            }
            j++;
        }

        System.out.println("Do-While Döngüsü:");
        int k = 1;
        do {
            if (k % 2 != 0) {
                System.out.println(k + " sayısının karesi: " + (k * k));
            }
            k++;
        } while (k <= 10);
    }
}