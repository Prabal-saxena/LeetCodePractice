package DepthFirstSearch;

public class FlattenBTreeToLinkedL {

    public static void main(String[] arg) {
        int[] arr = new int[]{1,2,3,-1,-1,4,-1,-1,5,-1,6,-1,-1};

        TreeNode root = treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        flatten(root);
    }
    private static TreeNode prev = null;

    public static void flatten(TreeNode root) {
        if (root == null) return;

        // reverse preorder: right → left → root
        flatten(root.right);
        flatten(root.left);

        root.right = prev;
        root.left = null;

        prev = root;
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
