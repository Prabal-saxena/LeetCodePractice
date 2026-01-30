package String;

import javax.swing.text.html.parser.Parser;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class FirstRepeatingCharacterInString {

    public static void main(String[] arg){
        String input = "cabaabd";
        System.out.print(firstRepeatingCharacter(input));
    }

    public static char firstRepeatingCharacter(String input){
        Queue<Character> queue = new LinkedList<>();
        input.chars().forEach(x-> queue.add((char) x));

        Set<Character> set = new HashSet<>();

        for (char ch : input.toCharArray()){
            if(queue.peek().equals(ch))
                queue.remove();

            if(set.contains(ch))
                return ch;
            set.add(ch);
        }
        return '0';
    }
}
