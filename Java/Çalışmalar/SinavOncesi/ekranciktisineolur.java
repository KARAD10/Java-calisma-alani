package SinavOncesi;

public class ekranciktisineolur {
    public static void main(String[] args) {
        int x = 0;
        while (x < 10) {
            x += 3;
            if (x == 6) {
                continue;
            }
            System.out.print(x + "  ");
        }
    }
}
