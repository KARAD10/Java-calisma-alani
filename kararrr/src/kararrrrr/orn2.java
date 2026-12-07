package kararrrrr;

import java.util.Scanner;

public class orn2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1.sayıyı giriniz: ");
        int sayi1 = input.nextInt();
        System.out.println("2.sayıyı giriniz: ");
        int sayi2 = input.nextInt();
        String sonuc= sayi1==sayi2 ? "ikisi eşittir" : sayi1 < sayi2 ? "ikincisi büyük işte ne uğraşıyon" : "1.si büyük";
        System.out.println(sonuc);
    }
}