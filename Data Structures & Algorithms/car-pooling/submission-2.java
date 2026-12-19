class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        // trips : [numppl, pickup, dropoff]
        Arrays.sort(trips, (a, b) -> Integer.compare(a[1], b[1]));

        // minHeap [dropoff, numppl]
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int numPass = 0;

        for (int[] trip : trips) {
            int ppl = trip[0];
            int pickup = trip[1];
            int dropoff = trip[2];

            // drop off anyone who needs it
            while (!minHeap.isEmpty() && minHeap.peek()[0] <= pickup) numPass -= minHeap.poll()[1];

            // pick up this group
            numPass += ppl;

            if (numPass > capacity)
                return false;

            minHeap.offer(new int[] {dropoff, ppl});
        }

        return true;
    }
}