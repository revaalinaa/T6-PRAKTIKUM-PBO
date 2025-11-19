package T6;
public class soal7 {
    public static void main(String[] args) {

    HitungThread t1 = new HitungThread("Thread A");
    HitungThread t2 = new HitungThread("Thread B");


        t1.start();
        t2.start();
    }
}
