package Stack;

public class StackNode {
    int val;
    StackNode previous;

    public StackNode() {
    }

    public StackNode(int val) {
        this.val = val;
    }

    public StackNode(int val, StackNode previous) {
        this.val = val;
        this.previous = previous;
    }
}
