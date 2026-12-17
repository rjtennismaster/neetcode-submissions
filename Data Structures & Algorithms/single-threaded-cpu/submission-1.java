class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        // order tasks by indexes
        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        // [readyTime, processingTime]
        Arrays.sort(order, (a, b) -> Integer.compare(tasks[a][0], tasks[b][0]));

        // min heap holds ready tasks, sort by processing time
        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> {
            if (tasks[a][1] != tasks[b][1])
                return Integer.compare(tasks[a][1], tasks[b][1]);

            return Integer.compare(a, b);
        });

        int[] res = new int[n];
        int r = 0;
        int i = 0;
        int time = 0;

        while (r < n) {
            // jump
            if (minHeap.isEmpty() && time < tasks[order[i]][0])
                time = tasks[order[i]][0];

            // load
            while (i < n && tasks[order[i]][0] <= time) minHeap.offer(order[i++]);

            // run
            int task = minHeap.poll();
            res[r++] = task;
            time += tasks[task][1];
        }

        return res;
    }
}