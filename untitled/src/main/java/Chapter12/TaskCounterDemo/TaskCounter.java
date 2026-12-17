package Chapter12.TaskCounterDemo;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

public class TaskCounter {
    private AtomicInteger completedCount = new AtomicInteger();
    private LongAdder totalCount = new LongAdder();

    // 记录一个任务完成
    public int completeTask(){
        return completedCount.incrementAndGet();
    }

    // 记录指定数量的任务处理
    public void recordTasks(long count){
        totalCount.add(count);
    }

    // 获取已完成任务数
    public int getCompletedCount(){
        return completedCount.get();
    }

    // 获取累计处理任务数
    public long getTotalCount(){
        return totalCount.sum();
    }

    // 尝试将任务完成数更新为指定值
    public boolean updateCompletedCount(int expected, int update){
        return completedCount.compareAndSet(expected,update);
    }
}
