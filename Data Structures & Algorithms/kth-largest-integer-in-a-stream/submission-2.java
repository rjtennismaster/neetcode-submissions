class KthLargest {
    PriorityQueue<Integer> minHeap;
    int k;

    public KthLargest(int k, int[] nums) {
        this.minHeap = new PriorityQueue<>();
        this.k = k;

        for (int n : nums)
            add(n);    
    }
    
    public int add(int val) {
        minHeap.offer(val);

        if (minHeap.size() > k)
            minHeap.poll();
        
        return minHeap.peek();
    }
}
