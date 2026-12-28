/**
 * LeetCode #155: Min Stack
 * Difficulty: Medium
 * Language: Java
 * Date: 2026-12-28T16:29:18.901Z
 */

//this problem uses the concept of auxiliary ds , here auxiliary stack is additional stack used to maintain extra information.
//we maintain two stacks: one for all actual values, another for minimum values

class MinStack {
    Deque<Integer> stack = new ArrayDeque<>();
    Deque<Integer> minStack = new ArrayDeque<>();
    public MinStack() {
         
    }
    
    public void push(int value) {
        stack.push(value);
        //push if minStack is empty or the incoming value is minimum(less than top of minstack)
        if(minStack.isEmpty() || value <= minStack.peek()){
            minStack.push(value);
        }
    }
    
    public void pop() {
        //if the no. we are removing(top of actual stack) is the current minimum(top of minstack), remove this fro minstack also so that it gets updated to the next minimum.
        if(stack.peek().equals(minStack.peek())){
            minStack.pop();
        }
        //always pop top element on this fn call
        stack.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */