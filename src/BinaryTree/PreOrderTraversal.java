package BinaryTree;

import java.sql.ClientInfoStatus;
import java.util.ArrayList;
import java.util.List;

public class PreOrderTraversal {

    public static void main(String[] arg) {
        int[] arr = new int[]{1,-1,2,3,-1,-1,-1};

        TreeNode root = BinaryTreeTraversalMethods.treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        preorderTraversal(root);
    }
    static List<Integer> list = new ArrayList<>();
    public static List<Integer> preorderTraversal(TreeNode root) {

        if(root == null)
            return new ArrayList<>();

        list.add(root.val);
        preorderTraversal(root.left);
        preorderTraversal(root.right);
        return list;
    }
}
