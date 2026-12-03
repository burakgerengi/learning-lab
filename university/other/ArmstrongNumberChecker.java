import java.util.Scanner;

public class ArmstrongNumberChecker {
    public static void main(String[] args) {
        // scanner tanimla
        Scanner sc = new Scanner(System.in);

        // sayi al
        System.out.println("bir sayi giriniz: ");
        int asilSayi = sc.nextInt();
        sc.close();
        int basamakSayisi = Integer.toString(asilSayi).length();
        int sayi = asilSayi;
        long toplam = 0;

        // main logic
        while (sayi > 0) {
            int basamak = sayi % 10;
            long basamakKuvveti = 1;
            for (int i = 0; i < basamakSayisi; i++) {
                basamakKuvveti *= basamak;
            }
            toplam += basamakKuvveti;
            sayi /= 10;
        }

        System.out.println("-> " + toplam);
        if (toplam == asilSayi) {
            System.out.println("sayi armstrong sayisidir.");
        } else {
            System.out.println("sayi armstrong sayisi degildir.");
        }
    }
}
