package leetcode.KadanesAlgo;

public class MaximumSubArray {
    static void main() {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};

        int n = maxSubArray(nums);
        System.out.println(n);
    }

    public static int maxSubArray(int[] nums) {

        int sum =0, max = Integer.MIN_VALUE;
        for (int num : nums) {
            sum += num;
            max = Math.max(sum, max);

            if (sum < 0) sum = 0;
        }
        return max;
    }
}
