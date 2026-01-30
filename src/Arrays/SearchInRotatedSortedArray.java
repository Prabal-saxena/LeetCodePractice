package Arrays;

import java.util.Arrays;

public class SearchInRotatedSortedArray {

    public static void main(String[] arg){
        int[] nums = new int[]{4,5,6,7,0,1,2};
        int target = 1;
        System.out.print(search(nums, target));
    }

    public static int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length -1;

        while (start<=end){
            int mid = start + (end - start)/2;

            if(target == nums[mid]) return mid;

            // check if left is sorted
            if(nums[mid] >= nums[end]){
                if(target >= nums[start] && target < nums[mid]){
                    end = mid -1;
                }else {
                    start = mid + 1;
                }
            }
            // Check if right is sorted
            else {
                if(target > nums[mid] && target <= nums[end]){
                    start = mid+1;
                }else {
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
}
