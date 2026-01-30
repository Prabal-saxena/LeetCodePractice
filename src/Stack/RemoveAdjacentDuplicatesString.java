package Stack;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import java.util.Stack;
import java.util.stream.Collectors;

public class RemoveAdjacentDuplicatesString {


    public static void main(String[] arg){
        String input = "abbaca";
        System.out.print(removeDuplicates(input));
    }
    public static String removeDuplicates(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i< s.length(); i++) {
            if (!stack.isEmpty() && stack.peek() == s.charAt(i)){
                    stack.pop();
                    continue;
            }
            stack.push(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        for(char c : stack){
            sb.append(c);
        }
        return sb.toString();
    }
}
