package BinarySearchTree;

import BinaryTree.TreeNode;

public class ValidateBST {

    public static void main(String[] arg){
        int[] arr = {5,1,-1,-1,6,3,-1,-1,7,-1,-1};
        BSTNode root = treeBuiltUp(arr);
        System.out.println("Tree has been built.");
        System.out.println(isValidBST(root));
    }

    public static boolean isValidBST(BSTNode root) {
        return helper(root, null, null);
    }

    public static boolean helper(BSTNode root, BSTNode min, BSTNode max){
        if(root == null) return true;

        if(min != null && root.val <= min.val){
            return false;
        }
        if(max != null && root.val >= max.val){
            return false;
        }

        boolean left = helper(root.left, min, root);
        boolean right = helper(root.right, root, max);

        return left && right;
    }
    private static int index = -1;
    public static BSTNode treeBuiltUp(int[] arr){
        if(index < arr.length -1)
            index++;
        else
            return null;

        if(arr[index] == -1)
            return null;

        BSTNode root = new  BSTNode(arr[index]);
        root.left = treeBuiltUp(arr);
        root.right = treeBuiltUp(arr);

        return root;
    }
}
