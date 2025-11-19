package T6;
public class ArrayDasar {
     public static void main(String[] args) {

        // Variasi 1: deklarasi lalu buat ukuran
        int[] angka1 = new int[5];
        System.out.println("Variasi 1 dibuat dengan ukuran 5.");

        // Variasi 2: deklarasi menggunakan bentuk lain
        int angka2[] = {1, 2, 3, 4, 5};
        System.out.println("Variasi 2 berisi elemen: ");
        for (int x : angka2) System.out.print(x + " ");
        System.out.println();

        // Variasi 3: langsung isi dengan elemen
        int[] angka3 = new int[]{10, 20, 30};
        System.out.println("Variasi 3 berisi elemen: ");
        for (int x : angka3) System.out.print(x + " ");
        System.out.println();
    }
}
