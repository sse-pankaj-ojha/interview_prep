package thread;

import java.util.List;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public class ForkJoinDemo1 extends RecursiveAction {
    private List<Long> data;
    private static final int THRESHOLD = 5;

    ForkJoinDemo1(List<Long> data) {
        this.data = data;
    }

    @Override
    protected void compute() {
        if(data.size() <= THRESHOLD){
            long sum = computeDirectly();
            System.out.println("Sum of " + data + " = " + sum);
        } else {
            int mid = data.size()/2;
            ForkJoinDemo1 task1 = new ForkJoinDemo1(data.subList(0, mid));
            ForkJoinDemo1 task2 = new ForkJoinDemo1(data.subList(mid, data.size()));
            invokeAll(task1, task2);
        }

    }

    private long computeDirectly() {
        long sum  =0;
        for(Long num : data){
            sum += num;
        }
        return sum;
    }

    static void main() {
        Random random = new Random();
        List<Long> data = random
                .longs(11, 1, 5)
                .boxed()
                .toList();

        ForkJoinPool pool = new ForkJoinPool();
        ForkJoinDemo1 task = new ForkJoinDemo1(data);
        pool.invoke(task);
    }
}
