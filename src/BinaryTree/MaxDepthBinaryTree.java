package BinaryTree;

public class MaxDepthBinaryTree {
    public static void main(String[] arg) {
        int[] arr = new int[]{1, 2, -1, -1, 3, 4, -1, 6, -1, -1, 5, -1, 7, -1, -1};

        TreeNode root = BinaryTreeTraversalMethods.treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        System.out.println("Depth of BTree is = " + maxDepth(root));
    }

    public static int maxDepth(TreeNode root) {
        if(root == null)
            return 0;

        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        return Math.max(left, right) + 1;
    }
}
