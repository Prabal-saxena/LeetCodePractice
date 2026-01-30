package BinarySearchTree;

public class SortedArrayToBST {
    public static void main(String[] arg){
        int[] arr = {1,3};
        BSTNode root = sortedArrayToBST(arr);
    }

    public static BSTNode sortedArrayToBST(int[] nums) {
        int start = 0, end = nums.length - 1;
        return helper(nums, start, end);
    }

    public static BSTNode helper(int[] nums, int start, int end){

        if(start> end)
            return null;
        int mid = start + (end - start)/2;
        BSTNode node = new BSTNode(nums[mid]);
        node.left = helper(nums, start, mid -1);
        node.right = helper(nums, mid +1, end);

        return node;
    }
}
