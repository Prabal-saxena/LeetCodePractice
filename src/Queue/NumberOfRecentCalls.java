package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class NumberOfRecentCalls {

    private Queue<Integer> queue;
    public NumberOfRecentCalls() {
        queue = new LinkedList<>();
    }

    public int ping(int t) {
        queue.add(t);
        while (t - queue.peek() > 3000){
            queue.remove();
        }
        System.out.println(queue.size());
        return queue.size();
    }
}

class NumberOfRecentCallsMain {
    public static void main(String[] args) {
        NumberOfRecentCalls obj = new NumberOfRecentCalls();
        obj.ping(642);
        obj.ping(1849);
        obj.ping(4921);
        obj.ping(5936);
        obj.ping(5957);
    }
}
