import java.util.Scanner;

public class kalkulator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double hargaSemangka = 3000;
        double hargaPisang = 5000;
        System.out.print("Masukkan jumlah semangka yang dibeli: ");
        int Semangka = input.nextInt();
        System.out.print("Masukkan jumlah pisang yang dibeli: ");
        int Pisang = input.nextInt();
        double total = (Semangka * hargaSemangka) + (Pisang * hargaPisang);
        System.out.print("Masukkan jumlah uang yang dibayarkan: ");
        double bayar = input.nextDouble();
        double kembalian = bayar - total;

        System.out.println("\n--- Struk Belanja ---");
        System.out.println("Jumlah semangka : " + Semangka+ " x " + hargaSemangka);
        System.out.println("Jumlah pisang   : " + Pisang + " x " + hargaPisang);
        System.out.println("Total belanja: " + total);
        System.out.println("Uang bayar   : " + bayar);
        System.out.println("Kembalian    : " + kembalian);

    }
}
