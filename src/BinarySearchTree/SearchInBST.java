package BinarySearchTree;

public class SearchInBST {

    public static void main(String[] arg){
        int[] arr = {3,2,1,5,6,4};
        int searchItem = 0;
        BSTNode root = CreateBST.createBST(arr);
        System.out.println(searchInBST(root ,searchItem));
    }

    public static boolean searchInBST(BSTNode root, int target){
        if(root == null) return false;
        if(root.val==target) return true;

        return target<root.val?searchInBST(root.left, target):searchInBST(root.right, target);
    }
}
