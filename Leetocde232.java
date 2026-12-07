class MyQueue {
    int s1[] = new int[1000];
    int s2[] = new int[1000];
    int top = -1;
    int bot = -1;
    public MyQueue() {
        
    }
    
    public void push(int x) {
        s1[++bot] = x;
    }
    
    public int pop() {
        if(top==-1){
            while(bot!=-1)
                s2[++top] = s1[bot--];
        }
        return s2[top--];
    }
    
    public int peek() {
        if(top==-1){
            while(bot!=-1)
                s2[++top] = s1[bot--];
        }
        return s2[top];
    }
    
    public boolean empty() {
        return bot == -1 && top == -1;
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */