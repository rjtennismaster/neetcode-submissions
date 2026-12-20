class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];

        for (char c : tasks) counts[c - 'A']++;
        // [freq]
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int c : counts) {
            if (c > 0)
                maxHeap.offer(c);
        }

        // [freq, cooldown]
        Queue<int[]> cooldown = new ArrayDeque<>();
        int time = 0;

        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {
            time++;

            if (!maxHeap.isEmpty()) {
                int task = maxHeap.poll();
                if (--task > 0)
                    cooldown.offer(new int[] {task, n + time});
            }

            if (!cooldown.isEmpty()) {
                if (time == cooldown.peek()[1])
                    maxHeap.offer(cooldown.poll()[0]);
            }
        }

        return time;
    }
}
