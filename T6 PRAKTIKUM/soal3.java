package T6;

import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = sc.nextInt();

        int[] data = new int[n];

        // Input elemen
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + " = ");
            data[i] = sc.nextInt();
        }

        // a. Tampilkan elemen terbesar & indeksnya
        int max = data[0], idxMax = 0;
        for (int i = 1; i < n; i++) {
            if (data[i] > max) {
                max = data[i];
                idxMax = i;
            }
        }
        System.out.println("Nilai terbesar = " + max + " pada indeks " + idxMax);

        // b. Jumlah & rata-rata
        int jumlah = 0;
        for (int x : data) jumlah += x;
        double rata = (double) jumlah / n;
        System.out.println("Jumlah = " + jumlah);
        System.out.println("Rata-rata = " + rata);

        // c. Jumlah elemen indeks genap
        int jGenap = 0;
        for (int i = 0; i < n; i += 2) jGenap += data[i];
        System.out.println("Jumlah index genap = " + jGenap);

        // d. Jumlah elemen indeks ganjil
        int jGanjil = 0;
        for (int i = 1; i < n; i += 2) jGanjil += data[i];
        System.out.println("Jumlah index ganjil = " + jGanjil);

        // e. Check hasil penjumlahan
        if (jumlah % 2 == 0) System.out.println("Jumlah bernilai GENAP");
        else System.out.println("Jumlah bernilai GANJIL");

        // f. Sorting
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (data[i] > data[j]) {
                    int temp = data[i];
                    data[i] = data[j];
                    data[j] = temp;
                }
            }
        }

        System.out.println("Hasil sorting: ");
        for (int x : data) System.out.print(x + " ");
    }
}
