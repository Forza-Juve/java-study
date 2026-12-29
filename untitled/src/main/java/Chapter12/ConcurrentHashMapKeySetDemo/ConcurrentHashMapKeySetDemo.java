package Chapter12.ConcurrentHashMapKeySetDemo;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapKeySetDemo {
    public static void main(String[] args) throws InterruptedException {
        //- 创建并发 Set。
        Set<String> set = ConcurrentHashMap.newKeySet();
        //- 添加元素，验证重复元素不会被添加。
        set.add("a");
        set.add("b");
        set.add("c");
        System.out.println(set);
        //- 删除元素，验证集合变化。
        set.remove("b");
        System.out.println(set);
        set.clear();
        //- 使用多个线程同时添加元素，验证并发写入后的集合结果。
        Thread threadA = new Thread(()->{
            for (int i = 0; i <= 5; i++) {
                set.add(Thread.currentThread().getName() + i);
            }
        },"ThreadA");
        Thread threadB = new Thread(()->{
            for (int i = 0; i <= 5; i++) {
                set.add(Thread.currentThread().getName() + i);
            }
        },"ThreadB");
        threadA.start();
        threadB.start();
        threadA.join();
        threadB.join();
        System.out.println(set);
    }
}
