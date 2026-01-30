package BinarySearchTree;

import BinaryTree.TreeNode;

public class BSTNode {

    int val;
    BSTNode left;
    BSTNode right;
    BSTNode() {
        this.val = -1;
        this.left = this.right = null;
    }
    BSTNode(int val) { this.val = val; }
    BSTNode(int val, BSTNode left, BSTNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
