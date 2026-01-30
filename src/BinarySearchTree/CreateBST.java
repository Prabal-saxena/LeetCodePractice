package BinarySearchTree;

public class CreateBST {

    public static void main(String[] args){
        int[] arr = {3,2,1,5,6,4};
        BSTNode root = createBST(arr);
        displayBST(root);
    }

    public static BSTNode createBST(int[] arr){
        BSTNode root = null;

        for(int val : arr){
            root = insertNode(root, val);
        }

        return root;
    }

    private static BSTNode insertNode(BSTNode root, int val){

        if(root == null)
            return new BSTNode(val);

        if(val < root.val)
            root.left = insertNode(root.left, val);
        else if (val > root.val)
            root.right = insertNode(root.right, val);

        return root;
    }

    public static void displayBST(BSTNode root){
        System.out.print(root.val + "-> ");

        if(root.left != null){
            displayBST(root.left);
            System.out.println("");
        }
        if (root.right != null){
            displayBST(root.right);
            System.out.println("");
        }
    }
}
