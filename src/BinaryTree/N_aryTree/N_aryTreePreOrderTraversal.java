package BinaryTree.N_aryTree;

import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class N_aryTreePreOrderTraversal {

    public static void main(String[] arg){
        int[] arr = {1,-1,2,3,4,5,-1,-1,6,7,-1,8,-1,9,10,-1,-1,11,-1,12,-1,13,-1,-1,14};
        NaryTreeNode root = N_aryTreeCreation.createNaryTree(arr);
//        N_aryTreeCreation.display(root);
        preorder(root);
        resultList.stream().forEach(System.out::println);
    }

    static List<Integer> resultList = new ArrayList<>();
    public static void preorder(NaryTreeNode root) {

        resultList.add(root.val);
        for (NaryTreeNode child : root.child) {
            preorder(child);
        }
    }
}
