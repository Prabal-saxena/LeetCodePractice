package BinaryTree.N_aryTree;

import java.util.ArrayList;
import java.util.List;

public class N_aryTreePostOrderTraversal {
    public static void main(String[] arg){
        int[] arr = {1,-1,2,3,4,5,-1,-1,6,7,-1,8,-1,9,10,-1,-1,11,-1,12,-1,13,-1,-1,14};
        NaryTreeNode root = N_aryTreeCreation.createNaryTree(arr);
//        N_aryTreeCreation.display(root);
        postorder(root);
    }

    public static List<Integer> postorder(NaryTreeNode root) {
        List<Integer> list = new ArrayList<>();
        recursion(root, list);
        return list;
    }

    public static void recursion(NaryTreeNode root, List<Integer> list){

        if(root == null) return;

        for (NaryTreeNode node : root.child){
            recursion(node, list);
        }
        list.add(root.val);
    }
}
