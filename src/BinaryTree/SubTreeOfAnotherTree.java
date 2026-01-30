package BinaryTree;

public class SubTreeOfAnotherTree {

    private int index = -1;
    public static void main(String[] arg) {
        int[] arr = new int[]{3,4,2,-1,-1,2,-1,-1,5,4,2,-1,-1,2,-1,-1,6,-1,-1};
        int[] brr = new int[]{4,1,-1,-1,2,-1,-1};

        IdenticalTreeValidation x = new IdenticalTreeValidation();
        TreeNode mainTree = x.treeBuiltUp(arr);

        IdenticalTreeValidation y = new IdenticalTreeValidation();
        TreeNode subTree = y.treeBuiltUp(brr);
        System.out.println("Tree has been built.");

        System.out.println("Is subTree exist as it is in main tree = " + subTreeOfAnotherTree(mainTree, subTree));
    }

    public static boolean subTreeOfAnotherTree(TreeNode root1, TreeNode root2){
        return searchSubTreeNode(root1, root2);
    }

    public static boolean searchSubTreeNode(TreeNode root1, TreeNode root2){

        if(root1 == null) return false;
        boolean isIdentical = false;

        if(root1.val == root2.val)
            isIdentical  = isIdentical(root1 , root2);

        boolean left = searchSubTreeNode(root1.left, root2);
        boolean right = searchSubTreeNode(root1.right, root2);
        return isIdentical || left || right;
    }

    public static boolean isIdentical(TreeNode root1, TreeNode root2){

        if(root1 == null && root2 == null)
            return root1 == root2;
        else if((root1 == null && root2 != null) || (root1 != null && root2 == null))
            return false;

        return  isIdentical(root1.left, root2.left) && isIdentical(root1.right, root2.right) && root1.val == root2.val;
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
