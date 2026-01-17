package test;


import java.util.Arrays;

public class SortingTest {
    static void main() {
        String[] arr = {"9", "5", "2", "13", "10", "xyz", "ddd", "a"};
        Arrays.sort(arr,
                (o1, o2) -> {
                    boolean flag1 = Character.isDigit(o1.charAt(0));
                    boolean flag2 = Character.isDigit(o2.charAt(0));

                    if(flag1 && flag2){
                        return Integer.parseInt(o1) - Integer.parseInt(o2);
                    }
                    if(flag1)
                        return -1;

                    if(flag2)
                        return 1;

                    return o1.compareTo(o2);
                });

        System.out.println(Arrays.toString(arr));
    }
}
