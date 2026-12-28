package Chapter12.ConcurrentHashMapBulkOperationsDemo;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapBulkOperationsDemo {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        long threshold1 = 1L;
        long threshold2 = Long.MAX_VALUE;
        map.put("Alice",95);
        map.put("Bob",82);
        map.put("Charlie",90);
        map.put("David",75);

        //search：查找分数大于等于 90 的学生，观察返回结果。
        String search1 = map.search(threshold1, (k, v) -> v >= 90 ? k : null);
        String search2 = map.search(threshold2, (k, v) -> v >= 90 ? k : null);
        System.out.println(search1);
        System.out.println(search2);

        //forEach：遍历并输出全部键值对。
        map.forEach(threshold1,
                (k,v) -> k + "->" + v,
                System.out::println
                );
        map.forEach(threshold2,
                (k,v) -> k + "->" + v,
                System.out::println
        );

        //reduce：计算所有分数的总和，预期结果为 342
        int sum1 =map.reduceValues(threshold1,Integer::sum);
        int sum2 =map.reduceValues(threshold2,Integer::sum);
        System.out.println(sum1);
        System.out.println(sum2);

        //练习一：forEach 转换与过滤
        map.forEach(threshold1,
                (k,v) -> v >= 90 ? k + "->" + v : null,
                System.out::println);

        //练习二：reduce 转换与过滤
        int sum3 = map.reduceValues(threshold1,
                v -> v >= 90 ? 1 : 0,
                Integer::sum);
        System.out.println(sum3);
    }
}
