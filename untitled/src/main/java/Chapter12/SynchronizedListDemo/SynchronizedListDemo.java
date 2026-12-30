package Chapter12.SynchronizedListDemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SynchronizedListDemo {
    public static void main(String[] args) throws InterruptedException {
        List<String> list = Collections.synchronizedList(new ArrayList<>());

        Thread threadA = new Thread(()->{
            for (int i = 0; i < 5; i++) {
                list.add(i+Thread.currentThread().getName());
            }
        },"A");
        threadA.start();
        threadA.join();
        synchronized(list){
            for(String s : list){
                System.out.println(s);
            }
        }
        Thread threadB = new Thread(()->{
            for (int i = 0; i < 5; i++) {
                list.add(i+Thread.currentThread().getName());
            }
        },"B");
        threadB.start();
        threadB.join();
        System.out.println(list);
    }
}
