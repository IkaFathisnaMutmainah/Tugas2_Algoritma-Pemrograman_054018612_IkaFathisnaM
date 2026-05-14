import java.util.Scanner;

public class tugas2_gajikaryawan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Untuk Input Golongan 
        System.out.print("Masukkan Golongan (A/B/C): ");
        char golongan = input.next().toUpperCase().charAt(0);

        // Untuk Input Jam Lembur 
        System.out.print("Masukkan Jumlah Jam Lembur: ");
        int jamLembur = input.nextInt();

        double gajiPokok = 0;
        double persenLembur = 0;

        if (golongan == 'A') {
            gajiPokok = 5000000;
        } else if (golongan == 'B') {
            gajiPokok = 6500000;
        } else if (golongan == 'C') {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan tidak valid!");
        }

        if (jamLembur == 1) {
            persenLembur = 0.30; 
        } else if (jamLembur == 2) {
            persenLembur = 0.32; 
        } else if (jamLembur == 3) {
            persenLembur = 0.34;
        } else if (jamLembur == 4) {
            persenLembur = 0.36; 
        } else if (jamLembur >= 5) {
            persenLembur = 0.38; 
        }

        double gajiLembur = gajiPokok * persenLembur;
        double totalPenghasilan = gajiPokok + gajiLembur;

        System.out.println("---------------------------");
        System.out.println("Jumlah Penghasilan: Rp " + (long)totalPenghasilan);

        input.close();
    }
}