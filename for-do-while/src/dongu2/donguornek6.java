package dongu2;

public class donguornek6
{
    public static void main(String[] args){
        System.out.println("For Döngüsü:");
        for (int i = 1; i <=5; i++) {
            System.out.println("5 x "+ i + "=" + (5*i));

        }
        System.out.println("\nWhile Döngüsü:");
        {
            int j = 1;
            while (j <= 5) {
                System.out.println("5 x "+ j + " = " + (5*j));
                j++;
            }
    }
        System.out.println("\nDo-While Döngüsü:");
        int k = 0;
        do {
            System.out.println("5 x "+ k + "= " + (5*k));
            k++;
        } while (k <= 10);
}
}