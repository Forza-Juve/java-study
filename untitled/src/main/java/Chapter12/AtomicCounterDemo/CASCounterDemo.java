package Chapter12.AtomicCounterDemo;

import java.util.concurrent.atomic.AtomicInteger;

public class CASCounterDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger count = new AtomicInteger(0);
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                boolean update = false;
                while (!update){
                    int oldCount = count.get();
                    int newCount = oldCount + 1;
                    update = count.compareAndSet(oldCount,newCount);
                }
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

        System.out.println(count.get());
    }
}
