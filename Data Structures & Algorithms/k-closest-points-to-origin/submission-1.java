class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap =
            new PriorityQueue<>((a, b) -> Integer.compare(dist(b), dist(a)));

        // fill heap
        for (int[] pt : points) {
            maxHeap.offer(pt);

            if (maxHeap.size() > k)
                maxHeap.poll();
        }

        int[][] res = new int[k][2];

        for (int i = 0; i < k; i++) {
            res[i] = maxHeap.poll();
        }

        return res;
    }

    private int dist(int[] pt) {
        return pt[0] * pt[0] + pt[1] * pt[1];
    }
}
