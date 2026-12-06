// 10'dan başlayarak 1'e kadar olan sayıları ekrana yazdıran bir Java programı yazınız. Bu işlemi for, while ve do-while döngüleri kullanarak yapınız.

public class ForWhileDoWhilereverse {
    public static void main(String[] args) {
        System.out.println("For Döngüsü:");
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        System.out.println("While Döngüsü:");
        int j = 10;
        while (j >= 1) {
            System.out.println(j);
            j--;
        }

        System.out.println("Do-While Döngüsü:");
        int k = 10;
        do {
            System.out.println(k);
            k--;
        } while (k >= 1);
    }
}
