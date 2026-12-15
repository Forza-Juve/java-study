package Chapter12.VolatileStopDemo;

public class VolatileStopDemo {
    public static void main(String[] args) throws InterruptedException {
        WorkerTask wt = new WorkerTask();
        Thread run = new Thread(wt::run);
        //Thread stop = new Thread(wt::stop);

        run.start();

        Thread.sleep(1);

        //stop.start();
        wt.stop();
        run.join();
    }
}
