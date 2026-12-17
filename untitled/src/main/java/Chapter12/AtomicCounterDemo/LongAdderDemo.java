package Chapter12.AtomicCounterDemo;


import java.util.concurrent.atomic.LongAdder;

public class LongAdderDemo {
    public static void main(String[] args) throws InterruptedException {
        LongAdder count = new LongAdder();
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                count.increment();
            }
        };
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(task);
            threads[i].start();
        }
        for (int i = 0; i < 10; i++) {
            threads[i].join();
        }

        System.out.println(count.sum());
    }
}
