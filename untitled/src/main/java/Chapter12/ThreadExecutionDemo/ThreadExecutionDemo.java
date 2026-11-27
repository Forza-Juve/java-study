package Chapter12.ThreadExecutionDemo;

public class ThreadExecutionDemo {
    //12.1 Demo实践判断
    public static void main(String[] args) {
        Runnable r1 = ()->{
            for (int i = 0; i < 5; i++) {
                try {
                    System.out.println(Thread.currentThread().getName());
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    //throw new RuntimeException(e);
                    System.out.println(e);
                }
            }

        };

        Runnable r2 = ()->{
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName());
            }
        };

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
    }
}
