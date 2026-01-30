package BinarySearchTree;

public class LowestCommonAncestorBST {

    public static void main(String[] arg){
        int[] arr = {6,2,8,0,4,7,9,3,5};
        BSTNode root = CreateBST.createBST(arr);
        BSTNode p = new BSTNode(0);
        BSTNode q = new BSTNode(5);
        System.out.println(lowestCommonAncestor(root ,p, q).val);
    }

    public static BSTNode lowestCommonAncestor(BSTNode root, BSTNode p, BSTNode q) {
//        if(root == null) return null;
//
//        if(p.val < root.val && q.val < root.val)
//            return lowestCommonAncestor(root.left, p, q);
//        if(p.val > root.val && q.val > root.val) {
//            return lowestCommonAncestor(root.right, p, q);
//        }
//        return root;

        int minVal = Math.min(p.val, q.val);
        int maxVal = Math.max(p.val, q.val);

        while(true){
            if(root.val < minVal) root = root.right;

            else if(root.val > maxVal) root = root.left;


            else return root;
        }
    }
}
