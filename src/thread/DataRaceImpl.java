package thread;

public class DataRaceImpl {
    static void main() {

        MyRunnable runnable3 = new MyRunnable();
        Thread thread3 = new Thread(runnable3);
        Thread thread4 = new Thread(runnable3);

        thread3.start();
        thread4.start();

        System.out.println("Final Counter Value :: " + runnable3.getCounter());


    }
}

class MyRunnable implements Runnable{
    int counter;

    public int getCounter(){
        return counter;
    }

    public void run(){
        for (int i =0;i<100;i++){
            counter++;
        }
    }
}
