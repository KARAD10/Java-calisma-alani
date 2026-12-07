package dizi1;

public class orn3 {
    public static void main(String[] args) {

        int[] sayi ={-100 , 4, 6, 8, 10, 12, 14, 16, 18, -300};

            int enB = sayi[0];
            int enK = sayi[0];

            for (int i:sayi ) {
                if (i > enB) {
                    enB = i;
                }
                else
                {
                    enK = i;
                }
            }
            System.out.println("En Büyük Sayı: " + enB);
            System.out.println("En Küçük Sayı: " + enK);
        }
    }

