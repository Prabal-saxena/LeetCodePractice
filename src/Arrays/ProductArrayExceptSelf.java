package Arrays;

import java.util.Arrays;

public class ProductArrayExceptSelf {
    public static void main(String[] arg){
        int[] nums = new int[]{-1,1,0,-3,3};

        System.out.print(Arrays.toString(productExceptSelf(nums)));
    }

    public static int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] left = new int[len];
        int[] right = new int[len];
        left[0] =1;
        right[len-1] =1;
        int[] result = new int[len];

        for(int i=1; i<len; i++){
            left[i]= left[i-1] * nums[i-1];
        }

        for (int i=len-2;i>=0; i--){
            right[i] = right[i+1] * nums[i+1];
        }

        for (int j=0; j<len;j++){
            result[j] = left[j] * right[j];
        }
        return result;
    }
}

