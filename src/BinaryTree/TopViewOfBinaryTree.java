package BinaryTree;

import java.util.*;
import java.util.stream.Stream;

public class TopViewOfBinaryTree {
    public static void main(String[] arg) {
        int[] arr = new int[]{1, 2, -1, -1, 3, 4, -1, 6, -1, -1, 5, -1, 7, -1, -1};

        TreeNode root = BinaryTreeTraversalMethods.treeBuiltUp(arr);
        System.out.println("Tree has been built.");

        topViewOfBinaryTree(root);
    }

    public static void topViewOfBinaryTree(TreeNode root){
        Map<Integer, Integer> map = levelOrderTraversal(root);
        for (Map.Entry<Integer, Integer> i : map.entrySet()){
            System.out.print(i.getValue() + ", ");
        }
    }

    public static Map<Integer, Integer> levelOrderTraversal(TreeNode root){
        Map<Integer, Integer> map = new HashMap<>();
        QueueNodes pair = new QueueNodes(root, 0);
        Queue<QueueNodes> queue = new LinkedList<>();
        queue.add(pair);

        while (queue.size() > 0){
            TreeNode currNode = queue.peek().key;
            int currValue = queue.peek().value;
            queue.remove();

            if(!map.containsKey(currValue))
                map.put(currValue, currNode.val);

            if(currNode.left != null){
                queue.add(new QueueNodes(currNode.left, currValue - 1));
            }
            if(currNode.right != null){
                queue.add(new QueueNodes(currNode.right, currValue + 1));
            }
        }
        return map;
    }
}

class QueueNodes {
    TreeNode key;
    int value;

    public QueueNodes(TreeNode root, int i) {
        this.key = root;
        this.value = i;
    }
}
