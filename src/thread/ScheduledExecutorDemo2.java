package thread;

import java.util.concurrent.*;

public class ScheduledExecutorDemo2 {
    static int count =0;
    static void main() throws InterruptedException {
        ScheduledExecutorService service = Executors.newScheduledThreadPool(1);

        Runnable task = () -> {
            count ++;
            System.out.println("Count :: " + count + " , Task executed at: " + System.currentTimeMillis());
        };

        ScheduledFuture<?> future = service.scheduleAtFixedRate(task, 5, 2, TimeUnit.SECONDS);

        while(count < 5){
            // wait until count reaches 5
            TimeUnit.MICROSECONDS.sleep(100);
        }
        System.out.println("Count reached 5, cancelling future.");
        future.cancel(true);

        service.shutdown();
    }
}
