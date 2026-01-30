package Arrays;

import javax.management.InstanceNotFoundException;
import java.util.*;

public class TwoSum {
    public static void main(String[] arg){
        int[] nums = new int[]{3,3};
        int target = 6;
        System.out.print(Arrays.toString(twoSum(nums, target)));
    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i<nums.length; i++){
            map.put(nums[i], i);
        }
        for(int j =0; j<nums.length; j++){
            int sarchElement = target - nums[j];
            if(map.containsKey(sarchElement) && map.get(sarchElement) != j)
                return new int[]{j, map.get(sarchElement)};
        }
        return null;
    }
}
