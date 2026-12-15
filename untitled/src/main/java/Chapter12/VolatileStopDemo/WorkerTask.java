package Chapter12.VolatileStopDemo;

public class WorkerTask {
    private volatile boolean running = true;

    public void run(){
        while (running){
            System.out.println("doing");
        }
    }

    public void stop(){
        this.running = false;
    }
}
