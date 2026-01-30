package BinaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeTraversalMethods {

    private static int index = -1;
    private static Queue<TreeNode> queue = new LinkedList<>();
    public static int depth = 1;
    public static void main(String[] arg){
        int[] arr = new int[]{ 1, 2, -1, -1, 3, 4, -1, 6, -1, -1, 5, -1, 7, -1, -1};

        TreeNode root = treeBuiltUp(arr);
        System.out.println("""
                Tree has been built.
                ===================================\n""");
        printTree(root, "");

        System.out.println("""
                ===================================
                Now Pre-Order Traversal the tree.
                ===================================\n""");

        preOrderTraversal(root);

        System.out.println("""
                \n\n===================================
                Now In-Order Traversal the tree.
                ===================================\n""");
        inOrderTraversal(root);

        System.out.println("""
                \n\n===================================
                Now Post-Order Traversal the tree.
                ===================================\n""");
        postOrderTraversal(root);

        System.out.println("""
                \n\n===================================
                Now Level-Order Traversal the tree.
                ===================================\n""");
        levelOrderTraversal(root);

        System.out.println("\n\nDepth of Tree = " + depth + "\n");

        System.out.println("""
                =============================
                Now Counting nodes in a tree.
                =============================\n""");
        int countNodes = countNodesInBinaryTree(root);

        System.out.println("No. of nodes in this Tree = " + countNodes + "\n");

        System.out.println("""
                =============================
                Sum of nodes in a tree..
                =============================\n""");
        int sumOfNodes = sumOfKeyOfNodesInBinaryTree(root);

        System.out.println("Sum of nodes in this Tree = " + sumOfNodes);
    }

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

    public static void preOrderTraversal(TreeNode root){

        if(root == null)
            return ;

        System.out.print(root.val + ", ");

        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    public static void inOrderTraversal(TreeNode root){

        if(root == null)
            return;

        inOrderTraversal(root.left);
        System.out.print(root.val + ", ");
        inOrderTraversal(root.right);
    }

    public static void postOrderTraversal(TreeNode root){

        if(root == null)
            return;

        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.print(root.val + ", ");
    }

    public static void levelOrderTraversal(TreeNode root){
        queue.add(root);
        queue.add(null);

        while (queue.size() > 0){
            TreeNode currentNode = queue.remove();

            if(currentNode == null){
                if(!queue.isEmpty()){
                    System.out.println();
                    depth++;
                    queue.add(null);
                    continue;
                }else
                    break;
            }

            System.out.print(currentNode.val + ", ");

            if(currentNode.left != null)
                queue.add(currentNode.left);
            if(currentNode.right != null)
                queue.add(currentNode.right);
        }
    }

    public static int countNodesInBinaryTree(TreeNode root){
        if(root == null) return 0;

        int leftCount = countNodesInBinaryTree(root.left);
        int rightCount =countNodesInBinaryTree(root.right);

        return leftCount + rightCount + 1;
    }

    public static int sumOfKeyOfNodesInBinaryTree(TreeNode root){
        if (root == null) return 0;

        int sumLeft = sumOfKeyOfNodesInBinaryTree(root.left);
        int sumRight = sumOfKeyOfNodesInBinaryTree(root.right);

        return sumLeft + sumRight + root.val;
    }

    public static void printTree(TreeNode root, String indent) {
        if (root == null) return;

        System.out.println(indent + root.val);
        printTree(root.left, indent + "  ");
        printTree(root.right, indent + "  ");
    }
}
