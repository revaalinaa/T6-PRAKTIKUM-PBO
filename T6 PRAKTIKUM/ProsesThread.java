package T6;
public class ProsesThread extends Thread{
    private String nama;

    public ProsesThread(String nama) {
        this.nama = nama;
    }

    @Override
    public void run() {
        System.out.println("Mulai menjalankan " + nama);

        for (int i = 1; i <= 5; i++) {
            System.out.println(nama + " - langkah ke : " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(nama + " terganggu!");
            }
        }

        System.out.println(nama + " selesai berjalan.\n");
    }
}

