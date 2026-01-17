package thread;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapImpl {
    Map<String, String> map = new ConcurrentHashMap<>() {
    };
    public ConcurrentHashMapImpl(){
        map.put("Name", "John");
        map.put("City", "New York");
        map.put("Country", "USA");
        map.put("Occupation", "Engineer");
    }

    void iterateMap(){
        Thread thread1 = new Thread(() ->{
            Iterator<String> itr = map.keySet().iterator();
            while (itr.hasNext()){
                System.out.println(map.get(itr.next()));
            }
        });

        thread1.start();
        System.out.println();

    }

    void modifyMap(){
        Thread thread2 = new Thread(() ->{
            for (String key : map.keySet()){
                if(key.equals("City")){
                    map.remove(key);
                }
            }
        });

        thread2.start();
        System.out.println();
    }

    static void main() {
        ConcurrentHashMapImpl impl = new ConcurrentHashMapImpl();
        impl.iterateMap();
        impl.modifyMap();
        impl.iterateMap();
    }
}
