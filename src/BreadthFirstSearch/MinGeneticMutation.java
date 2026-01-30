package BreadthFirstSearch;

import java.util.*;

public class MinGeneticMutation {

    public static void main(String[] arg){
        String[] bank = {"AACCGGTA"};
        String startGene = "AACCGGTT", endGene = "AACCGGTA";

        System.out.println("Min mutations: " + minMutation(startGene, endGene, bank));
    }

    public static int minMutation(String startGene, String endGene, String[] bank) {
        if(startGene.equals(endGene)) return 0;

        // Set to check if current string exist in bank
        Set<String> set = new HashSet<>(Arrays.asList(bank));

        // queue to add a string which is present in bank and next level of mutation
        Queue<String> queue = new LinkedList<>();
        queue.add(startGene);
        int level = 0;
        char[] charChoice = {'A', 'C', 'G', 'T'};

        // BFS Traversal
        while(!queue.isEmpty()){
            int sizeOfQueue = queue.size();
            level++; // moving to next mutation

            // Process all current level states
            for(int i = 0; i< sizeOfQueue; i++){
                char[] currStrArr = queue.poll().toCharArray();

                // Try checking each of the 8 positions
                for(int j =0; j< startGene.length();j++){
                    char original = currStrArr[j];

                    // Try all the given characters
                    for(char ch : charChoice){
                        currStrArr[j] = ch;
                        String newStr = String.valueOf(currStrArr);

                        // If reached the target & valid
                        if(newStr.equals(endGene) && set.contains(newStr)) return level;

                        // Is valid and not visited yet
                        if(set.remove(newStr)){
                            queue.add(newStr);
                        }
                    }
                    currStrArr[j] = original; // revert changes
                }
            }
            queue.poll();
        }
        return -1;
    }
}
