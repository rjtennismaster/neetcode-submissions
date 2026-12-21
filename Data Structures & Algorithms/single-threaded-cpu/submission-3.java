class Solution {
    public int[] getOrder(int[][] tasks) {
        // task : [readyTime, processingTime]
        int n = tasks.length;
        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        // order by increasing readyTime
        Arrays.sort(order, (a, b) -> Integer.compare(tasks[a][0], tasks[b][0]));

        // pq holds ready tasks, sort by PT [processingTime]
        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> {
            if (tasks[a][1] == tasks[b][1])
                return Integer.compare(a, b);

            return Integer.compare(tasks[a][1], tasks[b][1]);
        });

        int[] res = new int[n];
        int r = 0;
        int i = 0;
        int time = 0;

        while (r < n) {
            // jump
            if (minHeap.isEmpty() && time < tasks[order[i]][0])
                time = tasks[order[i]][0];

            // load, add all ready tasks
            while (i < n && tasks[order[i]][0] <= time) minHeap.offer(order[i++]);

            // run
            int task = minHeap.poll();
            res[r++] = task;
            time += tasks[task][1];
        }

        return res;
    }
}