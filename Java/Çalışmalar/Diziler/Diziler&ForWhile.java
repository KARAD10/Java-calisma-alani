package Diziler;

public class Diziler&ForWhile {
    public static void main(String[] args) {
        String[] dersadlari = new String[5];
        dersadlari[0] = "Matematik";
        dersadlari[1] = "Fizik";
        dersadlari[2] = "Kimya";
        dersadlari[3] = "Türkçe";
        dersadlari[4] = "Nesne Programlama";

        for (String ders : dersadlari) {
            System.out.println(ders);
        }
    }
}