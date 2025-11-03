import java.util.Scanner;

public class ukl_1a {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.println("PERHITUNGAN BIAYA EKSPEDISI");

        System.out.print("Masukkan Berat Paket (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan Jarak Tempuh (km): ");
        double jarak = input.nextDouble();

        System.out.print("Masukkan Panjang Paket (cm): ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan Lebar Paket (cm): ");
        double lebar = input.nextDouble();

        System.out.print("Masukkan Tinggi Paket (cm): ");
        double tinggi = input.nextDouble();

        double volume = panjang*lebar*tinggi;
        double biayaPerKg;

        
        if (jarak <= 10) {
            biayaPerKg = 4250;
        } else {
            biayaPerKg = 6000;
        }

        double biaya = berat*biayaPerKg;

        
        if (volume > 100) {
            biaya += 50000;
        }

        System.out.println("\nHASIL PERHITUNGAN");
        System.out.println("Volume paket : " + volume + " cm^3");
        System.out.println("Biaya kirim  : Rp " + biaya);
        input.close();
    }
}
