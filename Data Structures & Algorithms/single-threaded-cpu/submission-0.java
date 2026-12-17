class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;

        Integer[] order = new Integer[n];

        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(tasks[a][0], tasks[b][0]));

        // by shortest runtime [arrival, runtime]
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
                (a, b) -> {
                    if (tasks[a][1] != tasks[b][1])
                        return Integer.compare(tasks[a][1], tasks[b][1]);

                    return Integer.compare(a, b);
                }
        );

        int[] res = new int[n];
        int r = 0;
        int i = 0;
        int time = 0;

        while (r < n) {
            // move time to earliest available task
            if (minHeap.isEmpty() && time < tasks[order[i]][0]) {
                time = tasks[order[i]][0];
            }

            // add best tasks to heap
            while (i < n && tasks[order[i]][0] <= time) {
                minHeap.offer(order[i++]);
            }

            // poll best task from heap, process, move time
            int curr = minHeap.poll();
            res[r++] = curr;
            time += tasks[curr][1];
        }

        return res;
    }
}