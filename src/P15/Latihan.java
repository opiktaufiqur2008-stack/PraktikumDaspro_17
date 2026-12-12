package P15;

import java.nio.channels.Pipe.SourceChannel;
import java.util.Scanner;

public class Latihan {
    static double hitungNa(double kuis, double uts, double uas, double rataTugas) {
        double na = 0.0;
        na = 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
        return na;
    }
    static String tentukanStatus(double na){
        String status = " ";
        if (na >=50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        double kuis,uts,uas;
        double [] tugas = new double[5];
        double totalTugas = 0,rataTugas,na; 
        int i,jumlahMhs,jumlahLulus,jumlahTidakLulus;
        char tambah;
        String nama,status;

        jumlahMhs = 0;
        jumlahLulus = 0;
        jumlahTidakLulus = 0;

        do {
            totalTugas = 0;
            System.out.println("\n==========================================");
            System.out.print("Masukkan Nama Mahasiswa: ");
            System.out.println("\n==========================================");
            nama = opik.nextLine();
            jumlahMhs ++;
            
            do {
                System.out.println("\n====KUIS====");
                System.out.print("Masukkan Nilai Kuis: ");
                kuis = opik.nextDouble();
    
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai Tidak Valid! ");
                }
            } while (kuis < 0 || kuis > 100);
    
            do {
                System.out.println("\n====UTS====");
                System.out.print("Masukkan Nilai UTS: ");
                uts = opik.nextDouble();
    
                if (uts <0 || uts >100) {
                    System.out.println("Nilai Tidak valid! ");
                }
            } while (uts <0 || uts >100);
    
            do {
                System.out.println("\n====UAS====");
                System.out.print("Masukkan Nilai UAS: ");
                uas = opik.nextDouble();
    
                if (uas <0 || uas >100) {
                    System.out.println("Nilai Tidak valid! ");
                }
            } while (uas <0 || uas >100);
    
            for (i = 0; i < tugas.length; i++) {
                do {
                    System.out.println("\n====TUGAS====");
                    System.out.print("Masukkan nilai tugas ke-" + (i + 1) + ": ");
                    tugas [i] = opik.nextDouble();        
                    
                    if (tugas [i] <0 || tugas [i] >100) {
                        System.out.println("Nilai Tidak Valid! ");
                    }
                } while (tugas [i] <0 || tugas [i] >100);
    
                totalTugas += tugas[i];
            }
            rataTugas = totalTugas / tugas.length;
            System.out.println("rata rata tugas = " + rataTugas);
            
            totalTugas = 0;
            // memanggil metot
    
            na = hitungNa(kuis, uts, uas, rataTugas);
            System.out.println(na);
    
            status = tentukanStatus(na);
            System.out.println(status);

            if (status.equals("LULUs")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
    
            System.out.print("Apakah ingin menambahkan mahasiswa? (y/t): ");
            tambah = opik.next().charAt(0);
            opik.nextLine();

        } while (tambah == 'Y' || tambah == 'y');

        System.out.println("\n==========REKAP==========");
        System.out.println("Jumlah Mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah Lulus: " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus: " + jumlahTidakLulus);
        System.out.println("===========================");
    }
}
