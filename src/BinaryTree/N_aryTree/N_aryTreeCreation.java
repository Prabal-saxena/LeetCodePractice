package BinaryTree.N_aryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class N_aryTreeCreation {
    public static void main(String[] arg){
        int[] arr = {1, -1, 3, 2, 4, -1, 5, 6};
        NaryTreeNode root = createNaryTree(arr);
        display(root);
    }
    public static NaryTreeNode createNaryTree(int[] arr){
        NaryTreeNode root = null;
        NaryTreeNode currentNode = null;
        Queue<NaryTreeNode> parentQueue = new LinkedList<>();

        for (int x : arr){
            if(x == -1){
                currentNode = parentQueue.poll();
            }else {
                NaryTreeNode node = new NaryTreeNode(x);

                if(root == null){
                    root = node;
                }else {
                    currentNode.child.add(node);
                }
                parentQueue.add(node);
            }
        }
        return root;
    }

    public static void display(NaryTreeNode node) {
        System.out.print(node.val + " -> ");
        for (NaryTreeNode child : node.child) {
            System.out.print(child.val + " ");
        }
        System.out.println();

        for (NaryTreeNode child : node.child) {
            display(child);
        }
    }
}
