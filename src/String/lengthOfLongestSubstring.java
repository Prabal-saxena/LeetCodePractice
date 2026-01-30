package String;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class lengthOfLongestSubstring {

    public static void main(String[] arg){
        String input = "abcabcbb";
        System.out.print(lengthOfLongestSubstring(input));
    }

    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        int left =0;
        int maxLength = 0;

        Map<Character, Integer> map = new HashMap<>();

        for(int right = 0; right<s.length(); right++){
            char ch = s.charAt(right);
            if(map.containsKey(ch) && map.get(ch) >= left){
                left = map.get(ch) +1;
            }
            map.put(ch, right);
            maxLength= Math.max(maxLength, right-left +1);
        }
        return maxLength;
    }
}
