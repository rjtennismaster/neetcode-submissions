class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        // [ppl, pickup, dropoff]
        Arrays.sort(trips, (a, b) -> Integer.compare(a[1], b[1]));

        // [dropoff, ppl]
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int passengers = 0;

        for (int[] trip : trips) {
            int num = trip[0];
            int pickup = trip[1];
            int dropoff = trip[2];

            // drop off anyone who needs dropping off
            while (!minHeap.isEmpty() && minHeap.peek()[0] <= pickup)
                passengers -= minHeap.poll()[1];

            // pick up this group
            passengers += num;

            if (passengers > capacity)
                return false;

            minHeap.offer(new int[] {dropoff, num});
        }

        return true;
    }
}