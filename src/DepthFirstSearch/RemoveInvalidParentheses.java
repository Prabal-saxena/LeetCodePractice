package DepthFirstSearch;

import java.util.*;

public class RemoveInvalidParentheses {
    public static void main(String[] arg){
        String s = "()())()";
        System.out.println((Arrays.toString(removeInvalidParentheses(s).toArray())));
    }

    public static List<String> removeInvalidParentheses(String s) {
        recursion(s);
        return null;
    }

    public static int index = 0;
    public static Deque<Character> recursion(String s){
        return null;

    }
}
