class MinStack {

    Stack<Long> stack = new Stack<>();
    long min = 0;

    public MinStack() {
        
    }
    
    public void push(int val) {
        if (stack.isEmpty()) {
            stack.push(0L);
            min = val;
        } else {
            long encodeVal = val - min;
            if (val < min) {
                min = val;
            }
            stack.push(encodeVal);
        }
    }
    
    public void pop() {
        if (stack.peek() < 0) {
            min = min - stack.peek(); // adding -ve number
        }
        stack.pop();        
    }
    
    public int top() {
        if (stack.peek() < 0) {
            return (int) min;
        } else {
            return (int)(min + stack.peek());
        }
    }
    
    public int getMin() {
        return (int)min;
    }
}
