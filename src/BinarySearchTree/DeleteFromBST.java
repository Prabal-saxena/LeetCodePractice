package BinarySearchTree;

public class DeleteFromBST {
    public static void main(String[] arg){
        int[] arr = {3,2,1,5,4,7,6};
        int deleteItem = 5;
        BSTNode root = CreateBST.createBST(arr);
        BSTNode modifiedBST = deleteFromBST(root ,deleteItem);
        System.out.println("");
    }

    public static BSTNode deleteFromBST(BSTNode root, int target){
        if(root == null) return null;

        if(target < root.val){
            root.left = deleteFromBST(root.left, target);
        }else if(target > root.val){
            root.right = deleteFromBST(root.right, target);
        }else {
            if (root.left == null){
                BSTNode temp = root.right;
                root = null;
                return temp;
            } else if (root.right == null) {
                BSTNode temp = root.left;
                root = null;
                return temp;
            }else {
                BSTNode inorderSuccessor = reorderBST(root.right);
                root.val = inorderSuccessor.val;
                root.right = deleteFromBST(root.right, inorderSuccessor.val);
            }
        }
        return root;
    }

    public static BSTNode reorderBST(BSTNode root){
        while (root != null && root.left != null){
            root = root.left;
        }
        return root;
    }
}
