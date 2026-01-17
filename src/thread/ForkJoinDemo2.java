package thread;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.stream.Collectors;

public class ForkJoinDemo2 extends RecursiveTask<Long> {
    private List<Long> data;
    private static final int THRESHOLD = 5;

    ForkJoinDemo2(List<Long> data) {
        this.data = data;
    }
    @Override
    protected Long compute() {
        if(data.size() <= THRESHOLD){
            long sum = computeDirectly();
            System.out.println("Sum of " + data + " = " + sum);
            return sum;
        } else {
            int mid = data.size()/2;
            ForkJoinDemo2 task1 = new ForkJoinDemo2(data.subList(0, mid));
            ForkJoinDemo2 task2 = new ForkJoinDemo2(data.subList(mid, data.size()));
            invokeAll(task1, task2);
            return task1.join() + task2.join();
        }
    }
    private long computeDirectly() {
        long sum  =0;
        for(Long num : data){
            sum += num;
        }
        return sum;
    }

    public static void main(String[] args) {
        Random random = new Random();
        List<Long> data = random
                .longs(11, 1, 5)
                .boxed()
                .collect(Collectors.toList());

        ForkJoinPool pool = new ForkJoinPool();
        ForkJoinDemo2 task = new ForkJoinDemo2(data);
        System.out.println("Sum :: " + pool.invoke(task));
    }
}
