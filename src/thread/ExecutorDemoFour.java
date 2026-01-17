package thread;

import java.util.List;
import java.util.concurrent.*;

public class ExecutorDemoFour {
    static void main() throws InterruptedException {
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
        List<Callable<String>> taskList =List.of(task1, task2, task3);

        List<Future<String>> futures = service.invokeAll(taskList);
        futures.forEach(future -> {
            try {
                System.out.println(future.get());
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }
        });

        service.shutdown();
    }
}
