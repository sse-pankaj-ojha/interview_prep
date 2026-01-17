package thread;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorDemoThree {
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

        List<Callable<String>> taskList =List.of(task1, task2, task3);

        String result = service.invokeAny(taskList);
        System.out.println(result);

        service.shutdown();
    }
}
