import java.util.Stack;

public class PriceTracker {
    private Stack <Integer> stack;
    private Stack<Integer> minStack;

    public PriceTracker(){
        stack = new Stack<>();
        minStack = new Stack<>();
    }
    public void push(int price){
        stack.push(price);
        if (minStack.isEmpty()) {
            minStack.push(price);
        } else {
            minStack.push(Math.min(price, minStack.peek()));
        }
    }
    public void pop(){
        stack.pop();
        minStack.pop();
    }
    public int getMin(){
        return minStack.peek();
    }
    public static void main(String[] args) {

        PriceTracker tracker = new PriceTracker();

        tracker.push(5);
        tracker.push(3);
        tracker.push(7);

        System.out.println(tracker.getMin()); // 3

        tracker.pop();
        System.out.println(tracker.getMin()); // 3

        tracker.pop();
        System.out.println(tracker.getMin()); // 5
    }
}
