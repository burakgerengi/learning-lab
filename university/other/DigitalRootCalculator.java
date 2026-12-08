import java.util.Scanner;

public class DigitalRootCalculator {
    public static void main(String[] args) {

        // scanner tanimla
        Scanner sc = new Scanner(System.in);

        // sayi al
        System.out.println("bir sayı giriniz: ");
        long sayi = Math.abs((long) sc.nextInt());
        sc.close();

        // main logic
        do {
            int toplam = 0;

            while (sayi > 0) {
                int basamak = (int) (sayi % 10);
                toplam += basamak;
                sayi /= 10;
            }
            System.out.println("-> " + toplam);

            sayi = toplam;
        } while (sayi >= 10);
    }
}
