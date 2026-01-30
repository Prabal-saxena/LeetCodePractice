package BinaryTree.N_aryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class NaryTreeNode {
    public int val;

    public ArrayList<NaryTreeNode> child = new ArrayList<>();

    public NaryTreeNode(int val) {
        this.val = val;
    }
}
