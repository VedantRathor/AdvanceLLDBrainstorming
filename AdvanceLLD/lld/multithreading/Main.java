package multithreading;

public class Main {
    public static void main(String[] args) {
        // Extending Thread class
        // We are not creating thread here
        MyThread t1 = new MyThread();
        t1.start();
        t1.printMessage();

        // Implementing Runnable IF
        // Here we are only creating the thread and passing runnable - basically logic which this thread has to perform
        Thread t2 = new Thread(() -> {
            System.out.println("Thread: " + Thread.currentThread().getName());
        });

        t2.start();

        MyThreadUsingRunnable myThreadUsingRunnable = new MyThreadUsingRunnable(10);

        Thread t3 = new Thread(myThreadUsingRunnable);
        t3.start();

        myThreadUsingRunnable.printX();
    }
}

// Extending Thread class
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread: " + Thread.currentThread().getName());
    }

    public void printMessage() {
        System.out.println("is it main thread: " + Thread.currentThread().getName());
    }
}

class MyThreadUsingRunnable implements Runnable {
    int x;
    public MyThreadUsingRunnable(int x) {
        this.x = x;
    }

    @Override
    public void run() {
        System.out.println("MyThreadUsingRunnable: " + Thread.currentThread().getName());
    }

    public void printX() {
        System.out.println("x: " + this.x);
    }
}
