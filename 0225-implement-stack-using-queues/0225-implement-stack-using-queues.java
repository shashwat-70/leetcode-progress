class MyStack {

    Queue<Integer> Q1;
    Queue<Integer> Q2;

    public MyStack() {
        Q1=new ArrayDeque<Integer>();
        Q2=new ArrayDeque<Integer>();
    }
    
    public void push(int x) {
        Q1.add(x);    
    }
    
    public int pop() {
        int n1=Q1.size();
        for(int i=0;i<n1-1;i++){
            Q2.add(Q1.remove());
        }
        int n2=Q2.size();
        int x=Q1.remove();
        for(int i=0;i<n2;i++){
            Q1.add(Q2.remove());
        }
        return x;
    }
    
    public int top() {
        int temp=0;
        int n1=Q1.size();
        for(int i=0;i<n1;i++){
            temp=Q1.remove();
            Q2.add(temp);
        }
        int n2=Q2.size();
        for(int i=0;i<n2;i++){
            Q1.add(Q2.remove());
        }
        return temp;
    }
    
    public boolean empty() {
        return Q1.isEmpty();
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