package multithreading.interThreadCommunication;

public class ProducerConsumer1 {
    public static void main(String[] args) {
        Box box = new Box();

        Thread t1 = new Thread(() -> {
           box.producer(10);
        });

        Thread t2 = new Thread(box::consumer);

        t1.start();
        try {
            t1.join();
        } catch (Exception e) {}
        t2.start();
    }
}

class Box {
    volatile boolean flag = false;
    volatile Integer items = 0;

    public void producer(int val) {
        items = val;
        flag = true;
        System.out.println("Item produced: " + items);
    }

    public void consumer() {
        items = null;
        flag = false;
        System.out.println("Consumed");
    }
}
