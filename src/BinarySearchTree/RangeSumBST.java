package BinarySearchTree;

public class RangeSumBST {

    public static void main(String[] arg){
        int[] arr = {10,5,15,3,7,18};
        int low = 7, high = 15;
        BSTNode root = CreateBST.createBST(arr);
        System.out.println(rangeSumBST(root ,low, high));
    }

    public static int rangeSumBST(BSTNode root, int low, int high) {
        return helper(root, low, high);
    }

    public static int helper(BSTNode root, int low, int high){

        if(root == null) return 0;

        int x = 0;
        if(root.val >= low && root.val <= high)
            x = root.val;

        return helper(root.left, low, high) + helper(root.right, low, high) + x;
    }
}
