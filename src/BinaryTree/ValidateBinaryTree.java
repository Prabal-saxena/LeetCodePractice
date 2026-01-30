package BinaryTree;

public class ValidateBinaryTree {

    public static void main(String[] arg) {
        int[] arr = new int[]{1,2,-1,-1,2,-1,-1};

        TreeNode root = BinaryTreeTraversalMethods.treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        System.out.println("Is Tree a Binary Tree: " + isValidBST(root));
    }

    public static boolean isValidBST(TreeNode root) {
        return true;
    }
}
