package thread;

import java.util.concurrent.*;

public class CallableImpl {
    static void main() throws InterruptedException, ExecutionException {
        ExecutorService service = Executors.newFixedThreadPool(2);
        long startTime = System.currentTimeMillis();
        Future<String> future1 = service.submit(new Task1());
        Future<String> future2 = service.submit(new Task2());

        while (!future1.isDone() && !future2.isDone()) {
            System.out.println("Task not yet completed...");
            TimeUnit.SECONDS.sleep(1);
        }


        System.out.println(future2.get());

        long endTime = System.currentTimeMillis();
        System.out.println("Total Time Taken: " + (endTime - startTime) + " ms");
        service.shutdown();
    }
}

class Task1 implements Callable<String> {
    @Override
    public String call() throws Exception {
        TimeUnit.SECONDS.sleep(4);
        return "Task1 Completed";
    }
}


class Task2 implements Callable<String> {
    @Override
    public String call() throws Exception {
        TimeUnit.SECONDS.sleep(2);
        return "Task2 Completed";
    }
}