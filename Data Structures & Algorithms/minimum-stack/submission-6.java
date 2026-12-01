class MinStack {
    Stack<Integer> mainStack;
    Stack<Integer> lowestStack;

    public MinStack() {
        this.mainStack = new Stack<Integer>();
        this.lowestStack = new Stack<Integer>();
        // this.lowestStack.push(Integer.MAX_VALUE);
    }

    public void push(int val) {
        this.mainStack.push(val);
        if ( !this.lowestStack.isEmpty() && this.lowestStack.peek() < val) {
            this.lowestStack.push(this.lowestStack.peek());
        } else {
            this.lowestStack.push(val);
        }
    }

    public void pop() {
        this.mainStack.pop();
        this.lowestStack.pop();
    }

    public int top() {
        return (int) this.mainStack.peek();
    }

    public int getMin() {
        return this.lowestStack.peek();
    }
}
