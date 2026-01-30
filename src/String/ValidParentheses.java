package String;

import java.util.Stack;

public class ValidParentheses {
    public static void main(String[] arg){
        String input = "){";

        System.out.print(isValid(input));
    }

    public static boolean isValid(String s) {
        Stack<Character> stack=new Stack<>();
        for( char c : s.toCharArray()){
            if(c=='(' || c=='{' || c=='[')
                stack.push(c);
            else{
                if(stack.isEmpty()) return false;
                char top=stack.pop();
                if(c==')' && top!='(') return false;
                if(c==']' && top!='[') return false;
                if(c=='}' && top!='{') return false;
            }
        }
        return stack.isEmpty();
    }
}
