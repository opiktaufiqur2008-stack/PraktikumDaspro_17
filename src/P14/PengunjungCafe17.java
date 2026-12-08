package P14;

public class PengunjungCafe17 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");

       for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
       }
    }
    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1, tamu);
    }
}
