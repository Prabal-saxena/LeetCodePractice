package DepthFirstSearch;

import java.util.*;

public class WordBreak {

    public static void main(String[] arg){
        System.out.println(wordBreak("leetcode", new ArrayList<>(Arrays.asList("leet","code"))));
    }

    public static boolean wordBreak(String s, List<String> wordDict) {
        boolean[] decisionArray = new boolean[s.length()+1];
        HashSet<String> wordDictSet = new HashSet<>(wordDict);
        int maxLenOfDictWord = 0;
        for (String str: wordDict) {
            maxLenOfDictWord = Math.max(maxLenOfDictWord, str.length());
        }
        decisionArray[0] = true;

        for (int i = 1; i <= s.length(); i++){

            for (int backtrackIndex = i-1; backtrackIndex >= Math.max(0, i - maxLenOfDictWord); backtrackIndex--){
                if(decisionArray[backtrackIndex] && wordDictSet.contains(s.substring(backtrackIndex, i))){
                    decisionArray[i] = true;
                    break;
                }
            }
        }
        return decisionArray[s.length()];
    }
}
