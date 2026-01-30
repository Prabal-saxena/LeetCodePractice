package BreadthFirstSearch;

import java.util.*;

public class WordLadder {

    public static void main(String[] arg){
        List<String> wordList = new ArrayList<>(Arrays.asList("hot", "dot", "dog", "lot", "log", "cog"));
        String beginWord = "hit", endWord = "cog";

        System.out.println("Min mutations: " + ladderLength(beginWord, endWord, wordList));
    }
    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>(wordList);
        char[] alphabets = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        Queue<String> queue = new LinkedList<>();
        queue.add(beginWord);
        int level = 1;

        while (!queue.isEmpty()) {
            int queueSize = queue.size();
            level++;

            for (int i = 0; i<queueSize; i++){
                char[] currString = queue.poll().toCharArray();

                for(int j =0; j < beginWord.length(); j++){
                    char original = currString[j];

                    for(char ch : alphabets){
                        currString[j] = ch;
                        String mutated = String.valueOf(currString);

                        if(set.contains(mutated) && mutated.equals(endWord)) return level;

                        if(set.remove(mutated))
                            queue.add(mutated);
                    }
                    currString[j] = original;
                }
            }
        }
        return 0;
    }
}
