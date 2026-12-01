package P11;

import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        String nama;
        String tambah;
        int jam;
        int totalJam;
        int jamTerbanyak;

        int jumlahPegawai = 0;
        int jumlahLembur = 0;
        int jumlahTidakLembur = 0;

        do {
            System.out.println("\n===== REKAP JAM KERJA PEGAWAI =====");

            System.out.print("Masukkan nama pegawai: ");
            nama = opik.nextLine();

            totalJam = 0;
            jamTerbanyak = 0;

            // Input jam kerja selama 5 hari
            for (int hari = 1; hari <= 5; hari++) {

                do {
                    System.out.print("Jam kerja hari ke-" + hari + " (0-12): ");
                    jam = opik.nextInt();

                    if (jam < 0 || jam > 12) {
                        System.out.println("Jam tidak valid, ulangi");
                    }

                } while (jam < 0 || jam > 12);

                totalJam += jam;

                if (jam > jamTerbanyak) {
                    jamTerbanyak = jam;
                }
            }

            // Menentukan status lembur
            System.out.println("\n===== HASIL REKAP PEGAWAI =====");
            System.out.println("Nama pegawai       : " + nama);
            System.out.println("Total jam kerja    : " + totalJam);
            System.out.println("Jam kerja terbanyak: " + jamTerbanyak);

            if (totalJam > 40) {
                System.out.println("Status             : Lembur");
                jumlahLembur++;
            } else {
                System.out.println("Status             : Tidak lembur");
                jumlahTidakLembur++;
            }

            jumlahPegawai++;

            // Membersihkan karakter newline dari Scanner
            opik.nextLine();

            System.out.print("\nTambah pegawai? (y/t): ");
            tambah = opik.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

        // Menampilkan rekap akhir
        System.out.println("\n===== REKAP AKHIR =====");
        System.out.println("Jumlah pegawai        : " + jumlahPegawai);
        System.out.println("Jumlah pegawai lembur : " + jumlahLembur);
        System.out.println("Jumlah tidak lembur   : " + jumlahTidakLembur);


        opik.close();
    }
}
