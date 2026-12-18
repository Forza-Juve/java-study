package Chapter12.DeadlockDemo;

import java.util.concurrent.locks.ReentrantLock;

public class DeadlockDemo {
    private final ReentrantLock lockA = new ReentrantLock();
    private final ReentrantLock lockB = new ReentrantLock();
    public void taskA(){
        lockA.lock();
        System.out.println("taskA get lockA");
        lockB.lock();
        System.out.println("taskA get lockB");
    }
    public void taskB(){
        lockB.lock();
        System.out.println("taskB get lockB");
        lockA.lock();
        System.out.println("taskB get lockA");
    }

    public static void main(String[] args) throws InterruptedException {
        DeadlockDemo deadlock = new DeadlockDemo();
        Thread threadA = new Thread(deadlock::taskA);
        Thread threadB = new Thread(deadlock::taskB);
        threadA.start();
        threadB.start();
        threadA.join();
        threadB.join();
        System.out.println("over");
    }
}
