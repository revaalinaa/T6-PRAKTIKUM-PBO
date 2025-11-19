package T6;
public class soal5 {
     public static void main(String[] args) {
        int[][] matriks = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < matriks.length; i++) {
            int jumlah = 0;
            for (int j = 0; j < matriks[i].length; j++) {
                jumlah += matriks[i][j];
            }
            System.out.println("Jumlah baris ke-" + i + " = " + jumlah);
        }
    }
}
