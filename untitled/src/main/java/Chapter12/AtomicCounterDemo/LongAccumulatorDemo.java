package Chapter12.AtomicCounterDemo;

import java.util.concurrent.atomic.LongAccumulator;

public class LongAccumulatorDemo {
    public static void main(String[] args) {
        LongAccumulator la = new LongAccumulator(Long::max,Long.MIN_VALUE);
        la.accumulate(12L);
        la.accumulate(35L);
        la.accumulate(8L);
        la.accumulate(67L);
        la.accumulate(24L);
        System.out.println(la.get());
    }
}
