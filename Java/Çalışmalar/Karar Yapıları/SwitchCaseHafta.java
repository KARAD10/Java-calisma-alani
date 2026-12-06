import java.util.Scanner;

public class SwitchCaseHafta { 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen bir gün adı giriniz: ");
        String gunAdi = input.nextLine();

        switch (gunAdi) {
            case "pazartesi", "Pazartesi", "PAZARTESİ", "pzt", "PZT":
                System.out.println("bugün haftanın 1. günü.");
                break;
            case "salı", "Salı", "SALI", "sal", "SAL":
                System.out.println("bugün haftanın 2. günü.");
                break;
            case "çarşamba", "Çarşamba", "ÇARŞAMBA", "çar", "ÇAR":
                System.out.println("bugün haftanın 3. günü.");
                break;
            case "perşembe", "Perşembe", "PERŞEMBE", "per", "PER":
                System.out.println("bugün haftanın 4. günü.");
                break;
            case "cuma", "Cuma", "CUMA", "cum", "CUM":
                System.out.println("bugün haftanın 5. günü.");
                break;
            case "cumartesi", "Cumartesi", "CUMARTESİ", "cmt", "CMT":
                System.out.println("bugün haftanın 6. günü.");
                break;
            case "pazar", "Pazar", "PAZAR", "pzr", "PZR":
                System.out.println("bugün haftanın 7. günü.");
                break;
            default:
                System.out.println("Geçersiz gün adı.");
        }
    }
}
