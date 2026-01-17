package thread;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Collection1 {
    static void main() {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        for (Integer i : list) {
            System.out.println(i);
            //list.add(40);
        }


        List<Integer> list2 = new CopyOnWriteArrayList<>();
        list2.add(10);
        list2.add(20);
        list2.add(30);

        for (Integer i : list2) {
            System.out.println(i);
            list2.add(40);
        }

        System.out.println(list2);
    }
}
