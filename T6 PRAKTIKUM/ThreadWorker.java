package T6;
public class ThreadWorker extends Thread{
     private final String nama;

    public ThreadWorker(String nama) {
        this.nama = nama;
    }

    @Override
    public void run() {
        System.out.println("Thread " + nama + " mulai berjalan...");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println("Error: " + e);
        }
        System.out.println("Thread " + nama + " selesai.");
    }
}
