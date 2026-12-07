import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner inp=new Scanner(System.in);
        double matematik,fizik,kimya,turkce,tarih,muzik;

        System.out.print("Matematik notunuzu giriniz: ");
        matematik=inp.nextDouble();

        System.out.print("Fizik notunuzu giriniz: ");
        fizik=inp.nextDouble();

        System.out.print("Kimya notunuzu giriniz: ");
        kimya=inp.nextDouble();

        System.out.print("Türkçe notunuzu giriniz: ");
        turkce=inp.nextDouble();

        System.out.print("Tarih notunuzu giriniz: ");
        tarih=inp.nextDouble();

        System.out.print("Müzik notunuzu giriniz: ");
        muzik=inp.nextDouble();

        double ortalama=(matematik+fizik+kimya+turkce+tarih+muzik)/6;
        System.out.println("Ortalama: " + ortalama);

        String gk = (ortalama>=60) ? "Sınıfı Geçti" : "Sınıfta Kaldı";
        System.out.println("Ortalama: " + gk);
    }
}