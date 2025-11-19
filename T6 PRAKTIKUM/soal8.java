package T6;

import java.util.Scanner;

public class soal8 {
      public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread yang ingin dijalankan: ");
        int jumlah = input.nextInt();

        for (int i = 1; i <= jumlah; i++) {
            ThreadWorker t = new ThreadWorker("Thread-" + i);
            t.start();
        }
    }
}


