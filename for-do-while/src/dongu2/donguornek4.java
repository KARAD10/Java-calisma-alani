package dongu2;

public class donguornek4
{
    public static void main(String[] args) {
        System.out.println("For Döngüsü:");
        int f = 0;
        for (int i = 1; i <= 5; i++) {
            f += i;
        }
        System.out.println("1'den 5'e kadar olan sayıların toplamı: " + f);

        System.out.println("\nWhile Döngüsü:");
        int w = 0;
        int j = 1;
        while (j < 6) {
            w += j;
            j++;
        }
        System.out.println("1'den 5'e kadar olan sayıların toplamı: " + w);

        System.out.println("\nDo-While Döngüsü:");
        int d = 1;
        int k = 1;
        do {
            d *= k;
            k++;
        } while (k < 6);
        System.out.println("1'den 5'e kadar olan sayıların toplamı: " + d);
    }
}
