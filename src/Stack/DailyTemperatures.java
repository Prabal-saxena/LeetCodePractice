package Stack;

import java.util.*;

public class DailyTemperatures {

    public static void main(String[] arg){
        int[] input = new int[]{73,74,75,71,69,72,76,73};
        System.out.print(Arrays.toString(dailyTemperatures(input)));
    }

    public static int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i=0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                int prevIndex = stack.pop();
                result[prevIndex] = i - prevIndex;
            }
            stack.push(i);
        }
        return result;
    }
}
