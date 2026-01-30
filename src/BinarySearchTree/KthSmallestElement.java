package BinarySearchTree;

import java.util.List;
import java.util.Map;

public class KthSmallestElement {

    public static void main(String[] arg){
        int[] arr = {3,1,4,2};
        int target = 1;
        BSTNode root = CreateBST.createBST(arr);
        System.out.println(kthSmallest(root ,target));
    }

    static int preOrder = 0;
    public static int kthSmallest(BSTNode root, int target) {
        if(root == null)
            return -1;

        if(root.left != null) {
            int left = kthSmallest(root.left, target);
            if(left != -1)
                return left;
        }

        if(preOrder+1 == target)
            return root.val;

        preOrder = preOrder +1;

        if(root.right != null) {
            int right = kthSmallest(root.right, target);
            if(right != -1)
                return right;
        }
        return -1;
    }
}
