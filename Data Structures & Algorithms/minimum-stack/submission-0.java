class MinStack {
    Stack<List<Integer>> stack;
    public MinStack() {
        stack = new Stack<>();
    }
    
    public void push(int val) {
        int minElement = val;
        if (!stack.isEmpty()) {
            List<Integer> v = stack.peek();
            if (v.get(1) < minElement) {
                minElement = v.get(1);
            }
        }
        stack.push(new ArrayList<>(Arrays.asList(val, minElement)));
    }
    
    public void pop() {
        stack.pop();
    }
    
    public int top() {
        List<Integer> v = stack.peek();
        return v.get(0);
    }
    
    public int getMin() {
        List<Integer> v = stack.peek();
        return v.get(1);
    }
}
