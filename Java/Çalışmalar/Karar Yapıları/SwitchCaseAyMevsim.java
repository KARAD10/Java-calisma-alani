// Ay numarasına göre mevsim belirleme, kullanıcıdan 1-12 arasında bir ay numarası alınız ve switch-case yapısı kullanarak mevsimi ve numarası yazılan ayı belirleyiniz. 1-12 dışında bir değer girilirse "Geçersiz ay numarası" mesajı veriniz.


import java.util.Scanner;

public class SwitchCaseAyMevsim { 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen bir ay numarası giriniz (1-12): ");
        int ayNumarasi = input.nextInt();

        switch (ayNumarasi) {
            case 12:
            case 1:
            case 2:
                System.out.println(ayNumarasi + ". ay kış mevsimindedir.");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println(ayNumarasi + ". ay ilkbahar mevsimindedir.");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println(ayNumarasi + ". ay yaz mevsimindedir.");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println(ayNumarasi + ". ay sonbahar mevsimindedir.");
                break;
            default:
                System.out.println("Geçersiz ay numarası.");
        }
    }
}
 

