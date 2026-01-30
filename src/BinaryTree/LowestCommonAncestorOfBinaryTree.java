package BinaryTree;

import java.util.*;

public class LowestCommonAncestorOfBinaryTree {

    public static void main(String[] arg) {
        int[] arr = new int[]{1, 2, -1, -1, 3, 4, -1, 6, -1, -1, 5, -1, 7, -1, -1};

        TreeNode root = BinaryTreeTraversalMethods.treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        TreeNode p = getTreeNode(root, 4);
        TreeNode q = getTreeNode(root, 7);
        System.out.println("The Lowest Common Ancestor is = " + lowestCommonAncestor(root , p, q).val);
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        if(root == null) return null;

        if(root.val == p.val || root.val == q.val)
            return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null)
            return root;
        else if (left != null)
            return left;
        else
            return right;
    }

    public static TreeNode getTreeNode(TreeNode root, int desiredRootValue){

        if(root.val == desiredRootValue)
            return root;

        TreeNode left = null;
        TreeNode right = null;
        if(root.left != null) {
            left = getTreeNode(root.left, desiredRootValue);
        }
        if(root.right != null) {
            right = getTreeNode(root.right, desiredRootValue);
        }

        if (left != null)
            return left;
        else
            return right;
    }
}