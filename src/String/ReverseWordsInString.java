package String;

import java.util.Arrays;
import java.util.Set;
import java.util.Stack;

public class ReverseWordsInString {

    public static void main(String[] arg){
        String input = "a good   example";
        System.out.print(reverseWords(input));
    }

    public static String reverseWords(String s) {
        s = s.trim();
        String[] str = s.split("\\s+");
        StringBuffer buffer = new StringBuffer();
        for (int i=str.length-1; i>= 0; i--) {
            buffer.append(str[i]);
            if (i != 0)
                buffer.append(" ");
        }

        return buffer.toString();
    }
}
