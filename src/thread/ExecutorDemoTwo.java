package thread;

import java.util.concurrent.*;

public class ExecutorDemoTwo {
    static void main() throws ExecutionException, InterruptedException {
        ExecutorService service  = Executors.newFixedThreadPool(3);

        Callable<String> task1 = ()->{
            String threadName = Thread.currentThread().getName();
            return "Task 1 is executed by :: " + threadName;
        };

        Callable<String> task2 = ()->{
            String threadName = Thread.currentThread().getName();
            return "Task 2 is executed by :: " + threadName;
        };

        Callable<String> task3 = ()->{
            String threadName = Thread.currentThread().getName();
            return "Task 3 is executed by :: " + threadName;
        };

        Future<String> submit1 = service.submit(task1);
        Future<String> submit2 = service.submit(task2);
        Future<String> submit3 = service.submit(task3);

        System.out.println(submit1.get());
        System.out.println(submit2.get());
        System.out.println(submit3.get());

        service.shutdown();
    }
}
