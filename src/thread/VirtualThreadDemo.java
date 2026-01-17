package thread;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class VirtualThreadDemo {
    static void main() throws InterruptedException {
        Runnable task   = () -> System.out.println("Thread execution started :: " + Thread.currentThread());

        Thread thread1 = Thread.startVirtualThread(task);
        thread1.join();

        System.out.println();

        Thread thread2 = Thread.ofVirtual().unstarted(task);
        thread2.start();
        thread2.join();
        System.out.println();

        Runnable task2   = () -> System.out.println("Thread execution started by  " + Thread.currentThread().getName() + " builder threads");

        Thread.Builder builder  = Thread.ofVirtual().name("My Thread :: ", 1);
        Thread builderT1 = builder.start(task2);
        Thread builderT2 = builder.start(task2);
        Thread builderT3 = builder.start(task2);
        Thread builderT4 = builder.start(task2);


        builderT1.join();
        builderT2.join();
        builderT3.join();
        builderT4.join();

        System.out.println();

        ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();
        try {
            for (int i = 0; i < 5; i++) {
                Future<?> submit = executorService.submit(() -> System.out.println("Thread execution started by  " + Thread.currentThread()+ " executor service"));
                submit.get();
            }
            System.out.println("All tasks submitted");
        }catch (ExecutionException e) {
            e.printStackTrace();
        }
    }
}
