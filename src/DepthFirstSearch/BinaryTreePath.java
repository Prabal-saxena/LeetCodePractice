package DepthFirstSearch;

import BinaryTree.BinaryTreeTraversalMethods;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreePath {

    public static void main(String[] arg) {
        int[] arr = new int[]{1,2,-1,5,-1,-1,3,-1,-1};

        TreeNode root = treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        binaryTreePaths(root);
    }

    public static List<String> binaryTreePaths(TreeNode root) {
        List<String> answer = new ArrayList<String>();
        if (root != null) helper(root, "", answer);
        return answer;
    }

    public static void helper(TreeNode root, String path, List<String> answer) {
        if (root.left == null && root.right == null) answer.add(path + root.val);
        if (root.left != null) helper(root.left, path + root.val + "->", answer);
        if (root.right != null) helper(root.right, path + root.val + "->", answer);
    }

    static int index = -1;
    public static TreeNode treeBuiltUp(int[] arr){
        if(index < arr.length -1)
            index++;
        else
            return null;

        if(arr[index] == -1)
            return null;

        TreeNode root = new TreeNode(arr[index]);
        root.left = treeBuiltUp(arr);
        root.right = treeBuiltUp(arr);

        return root;
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {
        this.val = -1;
        this.left = this.right = null;
    }
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
