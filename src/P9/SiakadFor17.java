package P9;
// parameter unik absen 17
// Batas perulangan = 8 + (17 mod 5) = 10
// Batas kelusan = 55 + (17 mod 11) = 61
import java.util.Scanner;
public class SiakadFor17 {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        // double nilai, tertinggi = 0, terendah = 100;
        // int lulus = 0, tidakLulus = 0;

        // for (int i = 1; i <=10; i++) {
        //     System.out.print("Masukkan nilai mahasiswa ke-" + i + ": ");
        //     nilai = opik.nextDouble();
        //     if (nilai > tertinggi) {
        //         tertinggi = nilai;
        //     }
        //     if (nilai < terendah) {
        //         terendah = nilai;
        //     }
        //      if (nilai >= 61) {
        //         lulus++;
        //     } else {
        //         tidakLulus++;
        //     }
        // }
        // System.out.println("Nilai tertinggi: " + tertinggi);
        // System.out.println("Nilai terendah: " + terendah);
        // System.out.println("Jumlah mahasiswa lulus: " + lulus);
        // System.out.println("Jumlah mahasiswa tidak lulus: " + tidakLulus);

        int jumlahMahasiswa = 10;
        int nilai, tertinggi = 0, terendah = 100;
        int i = 1;

        do {
            System.out.print("Masukkan nilai mahasiswa ke-" + i + ": ");
            nilai = opik.nextInt();

            if (nilai > tertinggi) {
                tertinggi = nilai;
            }

            if (nilai < terendah) {
                terendah = nilai;
            }

            i++;
        } while (i <= jumlahMahasiswa);

        System.out.println("\nNilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);


        // int jumlahMahasiswa = 10;
        // int nilai, tertinggi = 0, terendah = 100;
        // int i = 1;

        // while (i <= jumlahMahasiswa) {
        //     System.out.print("Masukkan nilai mahasiswa ke-" + i + ": ");
        //     nilai = opik.nextInt();

        //     if (nilai > tertinggi) {
        //         tertinggi = nilai;
        //     }

        //     if (nilai < terendah) {
        //         terendah = nilai;
        //     }

        //     i++;
        // }

        // System.out.println("\nNilai tertinggi: " + tertinggi);
        // System.out.println("Nilai terendah: " + terendah);

        opik.close();;
    }
}
