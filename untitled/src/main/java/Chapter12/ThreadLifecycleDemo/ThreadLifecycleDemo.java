package Chapter12.ThreadLifecycleDemo;
/*
Day67 Demo 12.2.2-12.2.4 线程生命周期
 */

public class ThreadLifecycleDemo {

    public static void main(String[] args) throws InterruptedException {
        ReportTask rt = new ReportTask("t1",0);
        Thread t1 = new Thread(rt,"report-worker");
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.isAlive());
        t1.join();
        System.out.println(t1.getState());
        System.out.println(t1.isAlive());
    }
}
