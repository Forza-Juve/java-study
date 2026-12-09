package Chapter12.UnsafeBankDemo;

public class UnsafeBankDemo {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank(10,1000);
        Runnable runnable = ()-> {
            for (int i = 0; i < 20; i++) {
                try {
                    bank.transfer((int) (Math.random() * 10), (int) (Math.random() * 10),Math.random() * 1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable);
        Thread t3 = new Thread(runnable);
        Thread t4 = new Thread(runnable);
        Thread t5 = new Thread(runnable);
        Thread t6 = new Thread(runnable);
        Thread t7 = new Thread(runnable);
        Thread t8 = new Thread(runnable);
        Thread t9 = new Thread(runnable);
        Thread t10 = new Thread(runnable);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
        t7.start();
        t8.start();
        t9.start();
        t10.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();
        t6.join();
        t7.join();
        t8.join();
        t9.join();
        t10.join();

        System.out.println(bank.getTotalBalance());

    }
}
