package T6;
public class soal9 {
    public static void main(String[] args) {

        int[] age = {12, 4, 5, 2, 6};

        System.out.println("Perulangan memakai for biasa:");
        for (int i = 0; i < age.length; i++) {
            System.out.println(age[i]);
        }

        System.out.println("\nPerulangan memakai for-each:");
        for (int a : age) {
            System.out.println(a);
        }
    }
}
