package Stack;

import java.util.*;

public class EvaluateReversePolishNotation {

    public static void main(String[] arg){
        String[] input = new String[]{"10","6","9","3","+","-11","*","/","*","17","+","5","+"};
        System.out.print(evalRPN(input));
    }

    static Deque<Integer> stack = new ArrayDeque<>();
    static Set<String> operators = Set.of("+", "-", "*", "/");
    public static int evalRPN(String[] tokens) {

        for (int i = 0; i< tokens.length; i++){
            if(operators.contains(tokens[i])){
                int val1 = stack.pop();
                int val2 = stack.pop();

                switch (tokens[i]) {
                    case "+" -> stack.push(val2 + val1);
                    case "-" -> stack.push(val2 - val1);
                    case "*" -> stack.push(val2 * val1);
                    case "/" -> stack.push(val2 / val1);
                    default -> throw new IllegalArgumentException("operator is incorrect");
                }
            }else
                stack.push(Integer.parseInt(tokens[i]));
        }
        return stack.pop();
    }
}
