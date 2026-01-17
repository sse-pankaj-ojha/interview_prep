package thread;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorDemo3 {
    static int count =0;
    static void main() throws InterruptedException {
        ScheduledExecutorService service = Executors.newScheduledThreadPool(1);

        Runnable task = () -> {
            count ++;
            System.out.println("Count :: " + count + " , Task executed at: " + LocalDateTime.now());
        };

        ScheduledFuture<?> future = service.scheduleWithFixedDelay(task, 5, 2, TimeUnit.SECONDS);

        while(count < 5){
            // wait until count reaches 5
            TimeUnit.MICROSECONDS.sleep(100);
        }
        System.out.println("Count reached 5, cancelling future.");
        future.cancel(true);

        service.shutdown();
    }
}
