package leetcode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class KthLargest {
    static void main() {
        int[] nums = {3,2,1,5,6,4};
        List<Integer> list  = List.of(3,2,1,5,6,4);
        int k = 2;

        int result = findKthLargestUsingStreams(nums, k - 1);
        System.out.println(result);

        result = findKthLargestUsingQueue(nums, k);
        System.out.println(result);

    }

    private static int findKthLargestUsingQueue(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for(int i : nums){
            queue.add(i);
            if(queue.size() > k){
                queue.poll();
            }
        }
        System.out.println(queue);
        return queue.peek();
    }

    public static int findKthLargestUsingStreams(int[] nums, int k) {
        return Arrays.stream(nums)
                .boxed().sorted(Comparator.reverseOrder())
                .skip(k).findFirst().get();
    }
}
