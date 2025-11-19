package T6;

import java.util.Scanner;

public class soal6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        int count = 0;

        try {
            System.out.println("Masukkan angka (ketik 'stop' untuk selesai): ");

            while (true) {
                String input = sc.next();
                if (input.equalsIgnoreCase("stop")) break;

                int angka = Integer.parseInt(input);  // dapat error → ditangkap
                total += angka;
                count++;
            }

            double rata = (double) total / count;
            System.out.println("Rata-rata = " + rata);

        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka!");
        } catch (ArithmeticException e) {
            System.out.println("Tidak ada angka yang dimasukkan.");
        }
    }
}
