package P13;

import java.util.Scanner;

public class SIAKAD17 {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);
        int[][] nilai = new int[4][3];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai.length; j++) {
                System.out.print("Niai mata kuliah " +(j + 1)+ ": ");
                nilai[i][j] = opik.nextInt();
                totalPerSiswa += nilai[i][j];
            }

            System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
            System.out.println("\n========================================");
            System.out.println("Rata-rata nilai setiap mata kuliah:");

            for (int j = 0; j < nilai[0].length; j++) {
                double totalPerMatkul = 0;

                for (int k = 0; k < nilai.length; k++) {
                    totalPerMatkul += nilai[i][j];
                }
                System.out.println("Mata kuliah " + (j + 1) +": "+ totalPerMatkul/nilai.length);
            }
        }
    }
}
