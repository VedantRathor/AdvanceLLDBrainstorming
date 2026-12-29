package multithreading.interThreadCommunication;

public class ProducerConsumer3 {
    public static void main(String[] args) {
        Box3 box3 = new Box3();

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                try {
                    box3.producer(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                try {
                    box3.consumer();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        t1.start();
        t2.start();
    }
}

class Box3 {
    Integer items = null;
    boolean flag = false;

    synchronized void producer(Integer val) throws InterruptedException {
        while (flag == true) {
            wait();
        }

        items = val;
        flag = true;
        System.out.println("Inserted: " + items);

        notify();
    }

    synchronized void consumer() throws InterruptedException {
        while (flag == false) {
            wait();
        }

        System.out.println("Consumed: " + items);
        items = null;
        flag = false;
        notify();
    }
}
