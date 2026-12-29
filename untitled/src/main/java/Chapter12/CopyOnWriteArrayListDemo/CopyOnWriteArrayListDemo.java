package Chapter12.CopyOnWriteArrayListDemo;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListDemo {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        //- 添加三个元素。
        list.add("a");
        list.add("b");
        list.add("c");
        //- 创建迭代器。
        Iterator<String> iterator = list.iterator();
        //- 在迭代器创建后继续添加元素。
        list.add("d");
        //- 分别遍历迭代器和集合，验证快照行为。
        for(String s : list){
            System.out.println(s);
        }
        System.out.println("-------------------");
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
        list.clear();
        //- 使用多个线程同时添加元素，验证并发写入后的集合结果。
        Thread threadA = new Thread(() ->{
            for (int i = 0; i <= 5; i++) {
                list.add(Thread.currentThread().getName() + i);
            }
        },"A");
        Thread threadB = new Thread(() ->{
            for (int i = 0; i <= 5; i++) {
                list.add(Thread.currentThread().getName() + i);
            }
        },"B");
        threadA.start();
        threadB.start();
        threadA.join();
        threadB.join();
        System.out.println(list);
    }
}
