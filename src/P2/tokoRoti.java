
import java.util.Scanner;
public class tokoRoti {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // int HARGA_ROTI = 27000;
        // int MODAL = 1801250;
        // int JUMLAH_PEGAWAI = 4;

        // System.out.print("Masukkan jumlah kotak roti terjual: ");
        // int jumlahKotak = sc.nextInt();

        // int pendapatan = jumlahKotak * HARGA_ROTI;
        // int laba = pendapatan - MODAL;
        // int bagianPegawai = laba / JUMLAH_PEGAWAI;
        // int sisaKas = laba % JUMLAH_PEGAWAI;

        // System.out.println("\n===== TOKO ROTI =====");
        // System.out.println("Pendapatan    : " + pendapatan);
        // System.out.println("Laba          : " + laba);
        // System.out.println("Bagian pegawai: " + bagianPegawai);
        // System.out.println("Sisa kas      : " + sisaKas);

        // sc.close();


        int KAPASITAS_GALON = 19;
        int HARGA_GALON = 19500;
        int JAM_OPERASI = 8;
        // double JAM_OPERASI = 8;

        System.out.print("Masukkan jumlah air yang diproduksi (liter): ");
        int air = sc.nextInt();

        int jumlahGalon = air / KAPASITAS_GALON;
        int sisaAir = air % KAPASITAS_GALON;
        int pendapatan = jumlahGalon * HARGA_GALON;
        int rataPerJam = pendapatan / JAM_OPERASI;
        // double rataPerJam = pendapatan / JAM_OPERASI;

        System.out.println("Jumlah galon      : " + jumlahGalon);
        System.out.println("Sisa air (liter)  : " + sisaAir);
        System.out.println("Pendapatan        : " + pendapatan);
        System.out.println("Rata-rata per jam : " + rataPerJam);
        // System.out.printf("Rata-rata per jam : %.2f%n", rataPerJam);

        sc.close();
    }
}


