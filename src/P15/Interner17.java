package P15;

import java.util.Scanner;

public class Interner17 {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jumlahGagal = 0;
        int i = 0;
        double rataRata;
        String status;

        while (i < 5) {
            System.out.print("Input hasilUji[" + i + "]: ");
            hasilUji[i] = opik.nextDouble();

            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
            i++;
        }

        rataRata = hitungRataRata(hasilUji, jumlahGagal);
        status = tentukanStatus(rataRata);

        System.out.println("Jumlah Gagal : " + jumlahGagal);
        System.out.println("Rata-rata    : " + rataRata);
        System.out.println("Status       : " + status);

        opik.close();
    }

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int i = 0;
        int jumlahBerhasil;
        double rata = 0;

        jumlahBerhasil = 5 - jumlahGagal;

        if (jumlahBerhasil == 0) {
            rata = 0;
        } else {
            while (i < 5) {
                if (hasilUji[i] != 0) {
                    total = total + hasilUji[i];
                }
                i++;
            }
            rata = total / jumlahBerhasil;
        }

        return rata;
    }

    public static String tentukanStatus(double rataRata) {
        String status;

        if (rataRata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }

        return status;
    }
}
