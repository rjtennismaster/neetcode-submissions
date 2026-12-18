class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int s : stones)
            maxHeap.offer(s);
        
        while (maxHeap.size() > 1) {
            int y = maxHeap.poll();
            int x = maxHeap.poll();

            if (y != x)
                maxHeap.offer(y - x);
        }

        return !maxHeap.isEmpty() ? maxHeap.peek() : 0;
    }
}
