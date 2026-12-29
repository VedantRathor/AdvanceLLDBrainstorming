package multithreading.interThreadCommunication;

public class ProducerConsumer2 {
    public static void main(String[] args) {
        Box2 box2 = new Box2();

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                box2.producer(i);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                box2.consumer();
            }
        });

        t1.start();
        t2.start();
    }
}

class Box2{
    volatile Integer item = null;
    volatile boolean flag = false;

    synchronized void producer(Integer val) {
        while (item != null) { }
        try {
            Thread.sleep(100);
        } catch (Exception e) {}

        item = val;
        flag = true;
        System.out.println("Produced: " + item);
    }

    synchronized void consumer() {
        while (item == null) { }
        try {
            Thread.sleep(70);
        } catch (Exception e) {}

        System.out.println("Consumed: " + item);
        item = null;
        flag = false;
    }
}

// problem: this is a working solution, although we are wasting cpu time and resources basically in that while - this is called busy waiting
// but apart from this there is also one major issue which is: it can happen t1 gets chance, and before sout,
// context switch can happen and t2 gets the chance. so output can be like
// consumed: 10, produced: 10

// So what we want - some sort of atomicity as in if t1 gets chance it must complete producer() end to end, then only t2 can get chance
// but in this deadlock will happen at any point of time, if t2 gets chance first and item == null -> t2 will hold lock forever and will be in a while loop and t1 can never get a chance bcz t2 holds the lock lifetime