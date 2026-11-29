class MyStack {
    Queue<Integer> fresh; 
    Queue<Integer> stack;

    public MyStack() {
        fresh = new ArrayDeque<>();
        stack = new ArrayDeque<>();    
    }
    
    public void push(int x) {
        fresh.offer(x);

        while (!stack.isEmpty()) {
            fresh.offer(stack.poll());
        }

        Queue<Integer> temp = fresh;
        fresh = stack;
        stack = temp;
    }
    
    public int pop() {
        return stack.poll();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public boolean empty() {
        return stack.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */