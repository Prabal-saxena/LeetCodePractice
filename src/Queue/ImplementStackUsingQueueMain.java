package Queue;

public class ImplementStackUsingQueueMain {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        ImplementStackUsingQueues stack = new ImplementStackUsingQueues();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.pop();
        System.out.println(stack.empty());
        while (!stack.empty()){
            System.out.println(stack.pop());
        }
        System.out.println(stack.empty());
    }

}
