package BinaryTree;

public class DiameterOfBinaryTree {
    public static void main(String[] arg) {
        int[] arr = new int[]{1, 2, -1, -1, 3, 4, -1, 6, -1, -1, 5, -1, 7, -1, -1};

        TreeNode root = BinaryTreeTraversalMethods.treeBuiltUp(arr);
        System.out.println("Tree has been built.");
        diameterOfBinaryTree(root);

        System.out.println("Depth of BTree is = " + max);
    }

    static int max = 0;
    public static int diameterOfBinaryTree(TreeNode root){

        if(root == null) return 0;

        int leftDept = diameterOfBinaryTree(root.left);
        int rightDept = diameterOfBinaryTree(root.right);

        max = Math.max(max, leftDept + rightDept);
        return Math.max(leftDept, rightDept) + 1;
    }
}
