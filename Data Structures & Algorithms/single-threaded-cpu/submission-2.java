class Solution {
    public int[] getOrder(int[][] tasks) {
        // tasks [readyTime, processingTime]
        int n = tasks.length;
        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        // sort order based on earliest task readyTime
        Arrays.sort(order, (a, b) -> Integer.compare(tasks[a][0], tasks[b][0]));

        // hold ready task indexes in minHeap, by shortest task processingTime
        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> {
            if (tasks[a][1] == tasks[b][1])
                return Integer.compare(a, b);

            return Integer.compare(tasks[a][1], tasks[b][1]);
        });

        // order (task) index
        int i = 0;
        // result index
        int r = 0;
        int time = 0;
        int[] res = new int[n];

        while (r < n) {
            // jump
            if (minHeap.isEmpty() && time < tasks[order[i]][0])
                time = tasks[order[i]][0];

            // load ready tasks
            while (i < n && tasks[order[i]][0] <= time) minHeap.offer(order[i++]);

            // run, bump time
            int task = minHeap.poll();
            res[r++] = task;
            time += tasks[task][1];
        }

        return res;
    }
}