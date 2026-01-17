package leetcode;

public class ContainerWithMostWater {
    static void main() {
        int[] heights = {1,8,6,2,5,4,8,3,7};
        int n = heights.length;

        int left = 0, right = n-1;
        int maxWater = 0, curr = 0;

        int width =0, height = 0;
        while(left < right){
            width = right - left;
            height = Math.min(heights[left], heights[right]);
            curr = width * height;
            maxWater = Math.max(curr, maxWater);

            if (heights[left] < heights[right]) left++;
            else right --;
        }

        System.out.println(maxWater);
    }
}
