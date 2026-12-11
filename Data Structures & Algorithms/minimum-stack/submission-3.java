class MinStack {

    Stack<Integer> normalStack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();

    public MinStack() {
        
    }
    
    public void push(int val) {
        normalStack.push(val);
        if(minStack.isEmpty()) {minStack.push(val); return;}
        if(val < minStack.peek()) minStack.push(val);
        else minStack.push(minStack.peek());
    }
    
    public void pop() {
        normalStack.pop();
        minStack.pop();
    }
    
    public int top() {
        return normalStack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}
