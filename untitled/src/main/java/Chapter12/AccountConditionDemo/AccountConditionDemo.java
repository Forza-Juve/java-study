package Chapter12.AccountConditionDemo;

import java.util.concurrent.CountDownLatch;

public class AccountConditionDemo {
    public static void main(String[] args) throws InterruptedException {
        Account account = new Account(100);

        CountDownLatch ready = new CountDownLatch(1);

        Thread a = new Thread(
            ()->{
                try {
                    ready.countDown();
                    account.withdraw(150);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        );
        a.start();
        // 等待线程A发出准备信号
        ready.await();

        // 等待线程A真正进入Condition等待队列
        while (!account.hasWaitingThread()) {
            Thread.yield();
        }
        account.deposit(100);
        a.join();
        System.out.println("余额："+account.getBalance());
    }
}
