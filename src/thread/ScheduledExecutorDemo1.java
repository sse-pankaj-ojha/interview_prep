package thread;

import java.util.concurrent.*;

public class ScheduledExecutorDemo1 {
    static void main() throws ExecutionException, InterruptedException {
        ScheduledExecutorService service = Executors.newScheduledThreadPool(1);

        Runnable task = () -> {
            System.out.println("Task executed at: " + System.currentTimeMillis());
        };

        ScheduledFuture<?> future = service.schedule(task, 5, TimeUnit.SECONDS);

        System.out.println(future.get());

        service.shutdown();
    }
}
