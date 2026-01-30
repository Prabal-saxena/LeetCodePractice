package BinaryTree;

import java.util.ArrayList;
import java.util.List;

public class PostOrderTraversal {
    public static void main(String[] arg) {
        int[] arr = new int[]{1,-1,2,3,-1,-1,-1};

        TreeNode root = BinaryTreeTraversalMethods.treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        postorderTraversal(root);
        System.out.println("Tree has been built.");

    }
    static List<Integer> list = new ArrayList<>();
    public static List<Integer> postorderTraversal(TreeNode root) {

        if(root == null)
            return new ArrayList<>();

        postorderTraversal(root.left);
        postorderTraversal(root.right);
        list.add(root.val);
        return list;
    }
}
