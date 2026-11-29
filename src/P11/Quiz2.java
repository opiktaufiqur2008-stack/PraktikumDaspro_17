package P11;

import java.util.Scanner;

import javax.print.attribute.HashPrintJobAttributeSet;

public class Quiz2 {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        String namaPegawai;
        int jamKerja;
        int hari;
        int jamKerjaTebanyak = 0;

        
        System.out.print("Nama Pegawai: ");
        namaPegawai = opik.nextLine();
        do {
            System.out.print("Jam Kerja: ");
            jamKerja = opik.nextInt();
        } while (jamKerja<0);

        for (int i = 1; i <= jamKerja; i++) {
            // do {
            //     System.out.print("Jam kerja hari " + i + ": ");
            //     hari = opik.nextInt();
            //     if (hari <5) {
            //         System.out.println("Hari tidak Valid!");
                // }
            // } while (hari <5 );
            for (int j = 1; j <= hari; j++) {
                do {
                    System.out.print("Hari " + j + ": ");
                } while (hari <5);
            }

            jamKerja += hari;

            if (jamKerja < hari) {
                jamKerjaTebanyak =
            }

            String status;
            
            
        } 
        // for (int i = 1; i <= hari; i++) {
        //     for (int j = 5; j <= hari; j++) {
        //         if (hari <5) {
        //             System.out.print("tidak valid");
        //         }
        //     }
        // }
        // do {
        //     System.out.print("Jam kerja hari "  );
        // } while (condition);
            

    }
}
