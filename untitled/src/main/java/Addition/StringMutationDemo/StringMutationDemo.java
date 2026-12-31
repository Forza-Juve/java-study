package Addition.StringMutationDemo;

import java.nio.Buffer;

public class StringMutationDemo {
    public static void main(String[] args) throws InterruptedException {
        //1. 字符串构建
        //在 main 中完成：
        //1. 创建一个 String，拼接字符串并观察原变量引用的变化。
        String s1 = "A";
        System.out.println(System.identityHashCode(s1));
        s1 = s1 + "B";
        System.out.println(System.identityHashCode(s1));

        //2. 创建一个 StringBuilder，依次使用 append()、insert()、delete()、reverse()。
        StringBuilder s2 = new StringBuilder();
        s2.append("AB");
        System.out.println(s2);
        s2.insert(2,3);
        System.out.println(s2);
        s2.delete(0,1);
        System.out.println(s2);
        s2.reverse();

        //3. 调用 toString() 获取最终字符串。
        String s3 = s2.toString();
        System.out.println(s3);

        //4. 输出每一步的结果。

        //2. StringBuffer 并发修改
        //创建一个共享的 StringBuffer 对象。
        //- 创建两个线程，分别向其中追加 "A" 和 "B"。
        //- 每个线程循环追加1000次。
        //- 两个线程执行完毕后，输出最终字符串长度。
        //- 分别统计其中 A、B 的数量。
        StringBuffer buffer = new StringBuffer();
        Thread t1 = new Thread(()->{
            for (int i = 0; i < 100; i++) {
                buffer.append("A");
            }
        });
        Thread t2 = new Thread(()->{
            for (int i = 0; i < 100; i++) {
                buffer.append("B");
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(buffer.length());
        int countA = 0;
        int countB = 0;
        for (int i = 0; i < buffer.length(); i++) {
            if ("A".equals(buffer.charAt(i)+"")){
                countA++;
            }else{
                countB++;
            }
        }

        System.out.println("A:"+countA+",B:"+countB);

    }
}
