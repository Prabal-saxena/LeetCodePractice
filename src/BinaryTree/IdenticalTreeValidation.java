package BinaryTree;

import com.sun.source.tree.Tree;

public class IdenticalTreeValidation {

    private int index = -1;
    public static void main(String[] arg) {
        int[] arr = new int[]{1, 2, -1, -1, 3, 4, -1, 6, -1, -1, 5, -1, 7, -1, -1};
        int[] brr = new int[]{1, 2, -1, -1, 3, 4, -1, 6, -1, -1, 5, -1, 7, 3, -1};

        IdenticalTreeValidation x = new IdenticalTreeValidation();
        TreeNode root1 = x.treeBuiltUp(arr);

        IdenticalTreeValidation y = new IdenticalTreeValidation();
        TreeNode root2 = y.treeBuiltUp(brr);
        System.out.println("Tree has been built.");

        System.out.println("Is Tree Identical = " + isIdenticalTrees(root1, root2));
    }

    public static boolean isIdenticalTrees(TreeNode root1, TreeNode root2){

        if(root1 == null || root2 == null)
            return root1 == root2;

        boolean isLeft = isIdenticalTrees(root1.left, root2.left);
        boolean isRight = isIdenticalTrees(root1.right, root2.right);

        return isLeft && isRight && root1.val == root2.val;
    }

    public TreeNode treeBuiltUp(int[] arr){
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
