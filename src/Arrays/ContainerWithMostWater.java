package Arrays;

import java.util.Arrays;

public class ContainerWithMostWater {
    public static void main(String[] arg){
        int[] nums = new int[]{3,6,1};

        System.out.print(maxArea(nums));
    }

    public static int maxArea(int[] height) {
        int maxArea = 0;
        int left=0;
        int right = height.length - 1;

        while (right>left){
            int x = right - left;
            int y = Math.min(height[left], height[right]);
            int area = x*y;
            if(area>maxArea)
                maxArea = area;
            if (height[right]<height[left]){
                right--;
            }else if(height[left]==height[right]){
                left++;
                right--;
            }
            else if (height[right]>height[left]){
                left++;
            }
        }
        return maxArea;
    }
}
