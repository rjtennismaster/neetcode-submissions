class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        // [ppl, pickup, dropoff]
        Arrays.sort(trips, (a, b) -> Integer.compare(a[1], b[1]));

        // hold passengers [dropoff, ppl]
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int currPass = 0;

        for (int[] trip : trips) {
            int ppl = trip[0];
            int pickup = trip[1];
            int dropoff = trip[2];

            // dropoff anybody that needs it
            while (!minHeap.isEmpty() && minHeap.peek()[0] <= pickup)
                currPass -= minHeap.poll()[1];

            // pick up this group
            currPass += ppl;

            if (currPass > capacity)
                return false;

            minHeap.offer(new int[] {dropoff, ppl});
        }

        return true;
    }
}