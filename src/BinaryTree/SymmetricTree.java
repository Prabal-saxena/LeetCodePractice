package BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class SymmetricTree {

    public static void main(String[] arg) {
        int[] arr = new int[]{1,2,3,-1,-1,4,-1,-1,2,4,-1,-1,4,-1,-1};

        TreeNode root = BinaryTreeTraversalMethods.treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        System.out.println("Is Tree symmetric = " + isSymmetric(root));
    }

    public static boolean isSymmetric(TreeNode root) {

        return checkIsSymmetric(root.left, root.right);
    }

    public static boolean checkIsSymmetric(TreeNode root1, TreeNode root2){

        if(root1 == null || root2 == null)
            return root1 == root2;

        boolean leftRight = checkIsSymmetric(root1.left, root2.right);
        boolean rightLeft = checkIsSymmetric(root1.right, root2.left);
        boolean isEqual = root1.val == root2.val;

        return leftRight && rightLeft && isEqual;
    }

}
