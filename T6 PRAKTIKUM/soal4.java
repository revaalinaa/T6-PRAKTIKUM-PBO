package T6;

import java.util.Scanner;

public class soal4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = sc.nextInt();

        String[] nama = new String[n];
        int[] nilai = new int[n];
        String[] status = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Data ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = sc.next();
            System.out.print("Nilai: ");
            nilai[i] = sc.nextInt();

            if (nilai[i] < 50) status[i] = "Tidak Lulus";
            else status[i] = "Lulus";
        }

        System.out.println("\nDaftar Nilai Mahasiswa");
        System.out.println("No\tNama\tNilai\tStatus");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + "\t" + nama[i] + "\t" + nilai[i] + "\t" + status[i]);
        }
    }
}
