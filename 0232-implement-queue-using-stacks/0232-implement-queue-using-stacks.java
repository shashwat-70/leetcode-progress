class MyQueue {

    Stack<Integer> s1;
    Stack<Integer> s2;

    public MyQueue() {
        s1=new Stack<Integer>();
        s2=new Stack<Integer>();
    }
    
    public void push(int x) {
        s1.push(x);    
    }
    
    public int pop() {
        int n1=s1.size();
        for(int i=0;i<n1-1;i++){
            s2.push(s1.pop());
        }
        int x=s1.pop();
        int n2=s2.size();
        for(int i=0;i<n2;i++){
            s1.push(s2.pop());
        }
        return x;
    }
    
    public int peek() {
        int temp=0;
        int n1=s1.size();
        for(int i=0;i<n1;i++){
            temp=s1.pop();
            s2.push(temp);
        }
        int n2=s2.size();
        for(int i=0;i<n2;i++){
            s1.push(s2.pop());
        }
        return temp;
    }
    
    public boolean empty() {
        return s1.isEmpty();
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