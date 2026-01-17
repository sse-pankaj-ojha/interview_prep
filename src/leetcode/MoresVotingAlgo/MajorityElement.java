package leetcode.MoresVotingAlgo;

public class MajorityElement {
    static void main() {
        int[] arr = {10,9,9,9,10};

        int n = majorityElement(arr);
        System.out.println(n);

    }

    private static int majorityElement(int[] nums) {
        int n = nums.length;
        if(n ==1) return nums[0];

        int element =0;
        int count =0;
        for (int num : nums) {
            if (count == 0) {
                element = num;
                count++;
            } else {
                if (element == num) count++;
                else count--;
            }
        }
        return element;
    }
}
