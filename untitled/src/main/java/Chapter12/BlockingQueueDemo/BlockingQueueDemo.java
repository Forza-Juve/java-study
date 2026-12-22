package Chapter12.BlockingQueueDemo;

import java.util.concurrent.ArrayBlockingQueue;

public class BlockingQueueDemo {
    public static void main(String[] args) throws InterruptedException {
        ArrayBlockingQueue<? super Number> queue = new ArrayBlockingQueue<>(1);

        Runnable provider = () -> {
            try {
                queue.put(1);
                System.out.println("添加成功：1");
                queue.put(2);
                System.out.println("添加成功：2");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Runnable consumer = () -> {
            try {
                Object obj = queue.take();
                System.out.println("成功获取：" + obj);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Thread pt = new Thread(provider);
        Thread ct = new Thread(consumer);
        pt.start();
        Thread.sleep(1000);
        ct.start();
        ct.join();
        System.out.println("结束");

    }
}
