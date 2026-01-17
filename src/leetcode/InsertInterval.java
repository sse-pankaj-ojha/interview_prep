package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InsertInterval {
    static void main() {
        int[][] intervals = {{1,2},{3,5},{6,7},{8,10},{12,16}};
        int[] newInterval = {4,8};

        int[][] res = insert(intervals, newInterval);
        for(int[] i: res){
            System.out.println(Arrays.toString(i));
        }
    }


    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> list = new ArrayList<>();
        int n = intervals.length;

        //Adding before values
        for(int[] i : intervals){
            if(i[1] < newInterval[0]) list.add(i);
        }

        //Merge overlapping intervals
        for(int[] i : intervals){
            if (i[0] <= newInterval[1] && i[1] >= newInterval[0]) {
                newInterval[0] = Math.min(newInterval[0], i[0]);
                newInterval[1] = Math.max(newInterval[1], i[1]);
            }
        }
        list.add(newInterval);

        //Add remaining values
        for(int[] i : intervals){
            if(i[0] > newInterval[1]) list.add(i);
        }

        return list.toArray(new int[list.size()][]);
    }
}
