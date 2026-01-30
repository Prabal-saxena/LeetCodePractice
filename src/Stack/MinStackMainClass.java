package Stack;

public class MinStackMainClass {
    public static void main(String[] arg){
        MinStack obj = new MinStack();
        obj.push(1);
        obj.push(2);
        obj.push(-2);
        obj.push(-3);
        obj.pop();
        int param_3 = obj.top();
        int param_4 = obj.getMin();
    }
}
