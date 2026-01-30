package BinaryTree;

import java.util.ArrayList;
import java.util.List;

public class InOrderTraversal {

    public static void main(String[] arg) {
        int[] arr = new int[]{1,-1,2,3,-1,-1,-1};

        TreeNode root = BinaryTreeTraversalMethods.treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        inorderTraversal(root);
        System.out.println("Tree has been built.");

    }
    static List<Integer> list = new ArrayList<>();
    public static List<Integer> inorderTraversal(TreeNode root) {

        if(root == null)
            return new ArrayList<>();

        inorderTraversal(root.left);
        list.add(root.val);
        inorderTraversal(root.right);
        return list;
    }
}
