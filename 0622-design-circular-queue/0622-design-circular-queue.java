class MyCircularQueue {

    int[] data;
    int front;
    int rear;
    int size;

    public MyCircularQueue(int k) {
        data=new int[k];
        front=-1;
        rear=-1;  
        size=0;  
    }
    
    public boolean enQueue(int value) {
        if(this.isFull()){
            return false;
        }
        if(this.isEmpty()){
            front++;
            front=front%data.length;
        }
        rear++;
        rear=rear%data.length;
        data[rear]=value;
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if(this.isEmpty())  return false;
        front++;
        front=front%data.length;
        size--;
        if (this.isEmpty()) {
            front = -1;
            rear = -1;
        }
        return true;
    }
    
    public int Front() {
        if(this.isEmpty())  return -1;
        return data[front];
    }
    
    public int Rear() {
        if(this.isEmpty())  return -1;
        return data[rear];
    }
    
    public boolean isEmpty() {
        return size==0;
    }
    
    public boolean isFull() {
        return size==data.length;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */