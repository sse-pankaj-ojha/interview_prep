package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeIntervals {
    static void main() {
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};

        Arrays.sort(intervals, Comparator.comparing(i -> i[0]));
        List<int[]> res = new ArrayList<>();
        int[] newIn = intervals[0];

        for(int[] interval : intervals){
            if(interval[0]<=newIn[1]){
                newIn[1] = Math.max(interval[1], newIn[1]);
            } else {
                newIn = interval;
                res.add(newIn);
            }

        }

            System.out.println(res.size());

    }
}
