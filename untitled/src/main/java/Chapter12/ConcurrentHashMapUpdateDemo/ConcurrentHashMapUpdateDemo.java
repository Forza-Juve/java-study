package Chapter12.ConcurrentHashMapUpdateDemo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

public class ConcurrentHashMapUpdateDemo {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Long> chm = new ConcurrentHashMap<>();
        String apple = "apple";
        String banana = "banana";
        String orange = "orange";
        chm.compute(apple, (k, v) -> v == null ? 1 : v + 1);
        System.out.println(chm);
        chm.compute(apple, (k, v) -> v == null ? 1 : v + 1);
        System.out.println(chm);
        chm.computeIfAbsent(banana, k -> 1L);
        System.out.println(chm);
        chm.computeIfAbsent(banana, k -> 100L);
        System.out.println(chm);
        chm.computeIfPresent(apple, (k, v) -> v + 1L);
        System.out.println(chm);
        chm.computeIfPresent(orange, (k, v) -> v + 1L);
        System.out.println(chm);
        chm.merge(apple, 10L, Long::sum);
        System.out.println(chm);
        chm.merge("grape", 1L, Long::sum);
        System.out.println(chm);
    }
}
