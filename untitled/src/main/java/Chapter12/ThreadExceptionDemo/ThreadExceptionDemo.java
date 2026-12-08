package Chapter12.ThreadExceptionDemo;

/**
 * Day70练习Demo 12.3.3-12.3.5
 */
public class ThreadExceptionDemo {
    public static void main(String[] args) throws InterruptedException {
        Runnable r1 = ()->{
            System.out.println("r1");
            throw new RuntimeException("exception");
        };

        Thread t1 = new Thread(r1,"report-worker");
        t1.setUncaughtExceptionHandler((thread,exception) ->{
            System.err.println("Thread:"+thread.getName()+",Exception:"+exception.getMessage());
        });
        t1.setPriority(10);
        t1.start();
        t1.join();
        System.out.println(t1.getState());

    }
}
