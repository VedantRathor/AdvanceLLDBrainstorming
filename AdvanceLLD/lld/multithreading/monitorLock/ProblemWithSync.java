package multithreading.monitorLock;

public class ProblemWithSync {
    public static void main(String[] args) {
        System.out.println("main(): entered, thread: " + Thread.currentThread().getName());
        Bank bank = new Bank();

        Thread t1 = new Thread(bank::deposit);

        Thread t2 = new Thread(bank::withdraw);

        t1.start();
        t2.start();

        System.out.println("main(): entered, thread: " + Thread.currentThread().getName());
    }
}

class Bank {
    // Solution using custom locks
    final Object lock1 = new Object();
    final Object lock2 = new Object();
    void deposit() {
        synchronized (lock1) {
            System.out.println("deposit(): entered, thread: " + Thread.currentThread().getName());

            try {
                Thread.sleep(2000);
            } catch (Exception e) {

            }

            System.out.println("deposit(): exited, thread: " + Thread.currentThread().getName());
        }
    }

    void withdraw() {
        synchronized (lock2) {
            System.out.println("withdraw(): entered, thread: " + Thread.currentThread().getName());

            try {
                Thread.sleep(2000);
            } catch (Exception e) {

            }

            System.out.println("withdraw(): exited, thread: " + Thread.currentThread().getName());
        }
    }
}
