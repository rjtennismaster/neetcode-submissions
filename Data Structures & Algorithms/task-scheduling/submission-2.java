class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        for (char c : tasks) counts[c - 'A']++;

        // max heap of counts
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int c : counts) {
            if (c > 0)
                maxHeap.offer(c);
        }

        int time = 0;

        // [count, readyTime]
        Queue<int[]> cooldown = new ArrayDeque<>();

        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {
            time++;

            if (!maxHeap.isEmpty()) {
                int remaining = maxHeap.poll() - 1;
                if (remaining > 0)
                    cooldown.offer(new int[] {remaining, n + time});
            }

            if (!cooldown.isEmpty() && cooldown.peek()[1] == time)
                maxHeap.offer(cooldown.poll()[0]);
        }

        return time;
    }
}
