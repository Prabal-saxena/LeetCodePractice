package Queue;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ImplementStackUsingQueues {

    private Queue<Integer> queue1;
    private Queue<Integer> queue2;

    public ImplementStackUsingQueues() {
        this.queue1 = new LinkedList<>();
        this.queue2 = new LinkedList<>();
    }

    public void push(int x) {
        queue1.add(x);
    }

    public int pop() {
        while (queue1.size() > 1){
            queue2.add(queue1.remove());
        }
        int lastElement = queue1.remove();
        while (queue2.size() >= 1){
            queue1.add(queue2.remove());
        }
        return lastElement;
    }

    public int top() {
        while (queue1.size() > 1){
            queue2.add(queue1.remove());
        }
        int lastElement = (int) queue1.remove();
        queue2.add(lastElement);
        while (queue2.size() >= 1){
            queue1.add(queue2.remove());
        }
        return lastElement;
    }

    public boolean empty() {
        return queue1.isEmpty();
    }
}
