import java.util.Scanner;

public class TernaryBuyuk2 {
    public static void main(String[] args) {
    Scanner input =new Scanner(System.in);
        System.out.println("1.sayıyı giriniz: ");
        int sayi1=input.nextInt();
        System.out.println("2.sayıyı giriniz: ");
        int sayi2=input.nextInt();
        String sonuc= sayi1>sayi2 ? "birinci sayı büyük" : "ikincisi büyük";
        System.out.println(sonuc);
    }
}