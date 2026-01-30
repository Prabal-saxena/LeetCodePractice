package Stack;

import LinkedList.ListNode;

public class MinStack {

    StackNode minNode = new StackNode(Integer.MAX_VALUE);
    StackNode pointerNode;
    public MinStack MinStack() {
        return new MinStack();
    }

    public void push(int val) {
        if(pointerNode != null)
            pointerNode = new StackNode(val,pointerNode);
        else
            this.pointerNode = new StackNode(val);

        if(this.minNode != null && minNode.val >= pointerNode.val)
            this.minNode = new StackNode(pointerNode.val, minNode);
    }

    public void pop() {
        if(pointerNode != null && pointerNode.val == minNode.val)
            minNode = minNode.previous;
        if(pointerNode != null)
            pointerNode = pointerNode.previous;
        else
            throw new NullPointerException();
    }

    public int top() {
        if (pointerNode != null)
            return pointerNode.val;
        else
            throw new NullPointerException();
    }

    public int getMin() {
        if (minNode != null)
            return minNode.val;
        else throw new NullPointerException();
    }
}
