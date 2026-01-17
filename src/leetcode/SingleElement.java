package leetcode;

public class SingleElement {
    static void main() {
        int[]  nums = {1,1,2,3,3,4,4,8,8};

        int n = singleNonDuplicate(nums);

        System.out.println(n);



    }

    public static int singleNonDuplicate(int[] nums) {
        int start = 0, end = nums.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            // Ensure mid is even (pairs start at even indices)
            if (mid % 2 == 1) mid--;

            if (nums[mid] == nums[mid + 1]) {
                start = mid + 2;
            } else {
                end = mid;
            }
        }
        return nums[start];
    }
}
