package Latihan;

public class array1 {
    public static void main(String[] args) {
        int [] nilai = {80,85,78,96,90,82,86};
        int key = 96;
        int hasil = -1;

        for (int i = 0; i < nilai.length; i++) {
            if (key == nilai [i]) {
                hasil = 1;
                break;    
            }
        }
        
    }
}
