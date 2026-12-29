package multithreading.monitorLock;

public class RaceCondition {
    public static void main(String[] args) {
        System.out.println("main(): started");

        Thread t1 = new Thread(() -> {
            for (int i = 1; i<= 10000; i++) {
                Counter.increment();
            }
        });

        Thread t2 = new Thread(() -> {
           for (int i = 1; i <= 10000; i++) {
               Counter.increment();
           }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {

        }

        System.out.println(Counter.count);
        System.out.println("main(): exited");
    }
}

class Counter {
    static int count = 0;
    synchronized static public void increment() {
        count++;
    }
}
