package Chapter12.ReentrantLockInventoryDemo;
/**
 * day71 12.4.2-12.4.3练习Demo
 */

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockInventoryDemo {
    private final ReentrantLock lock = new ReentrantLock();

    private int stock;

    public ReentrantLockInventoryDemo(int initialStock){
        this.stock = initialStock;
    }

    public int getStock() {
        lock.lock();
        try{
            return this.stock;
        } finally {
            lock.unlock();
        }
    }

    public boolean reserve(int quantity){
        lock.lock();
        try{
           int stock = this.getStock();
           if(quantity > stock) {
               System.out.println(Thread.currentThread().getName() + "线程预留失败：false");
               return false;
           }
           this.stock -= quantity;
           System.out.println(Thread.currentThread().getName() + "线程预留成功：true");
           return true;
        }finally{
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReentrantLockInventoryDemo rlid = new ReentrantLockInventoryDemo(10);
        Thread t1 = new Thread(
                () -> rlid.reserve(7)
        );
        Thread t2 = new Thread(
                () -> rlid.reserve(7)
        );
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("最终库存："+rlid.getStock());
    }
}
