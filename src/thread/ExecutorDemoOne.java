package thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorDemoOne {
    static void main() {
        ExecutorService service  = Executors.newSingleThreadExecutor();

        service.execute( ()-> System.out.println("Thread Name :: " + Thread.currentThread().getName()));

        service.shutdownNow();
    }
}
