class MyCircularQueue {
    int[] data;
    int head;
    int size;

    public MyCircularQueue(int k) {
        data = new int[k];
        head = 0;
        size = 0;    
    }

    private int hash(int key) {
        return key % data.length;
    }
    
    public boolean enQueue(int value) {
        // adding to tail + 1
        if (isFull()) 
            return false;
        int spot = head + size;
        data[hash(spot)] = value;
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if (isEmpty())
            return false;
        head = head + 1;
        size--;
        return true;
    }
    
    public int Front() {
        if (isEmpty())
            return -1;

        return data[hash(head)];
    }
    
    public int Rear() {
        if (isEmpty())
            return -1;
        int tail = head + (size - 1);
        return data[hash(tail)];
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size == data.length;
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