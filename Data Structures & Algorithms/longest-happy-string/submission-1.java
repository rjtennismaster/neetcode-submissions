class Solution {
    public String longestDiverseString(int a, int b, int c) {
        // [count, char]
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((x, y) -> Integer.compare(y[0], x[0]));

        // fill heap
        if (a > 0)
            maxHeap.offer(new int[] {a, 'a'});
        if (b > 0)
            maxHeap.offer(new int[] {b, 'b'});
        if (c > 0)
            maxHeap.offer(new int[] {c, 'c'});

        StringBuilder res = new StringBuilder();

        while (!maxHeap.isEmpty()) {
            int[] first = maxHeap.poll();
            int len = res.length();
            boolean isBlocked =
                len >= 2 && res.charAt(len - 1) == first[1] && res.charAt(len - 2) == first[1];

            if (isBlocked) {
                if (maxHeap.isEmpty())
                    break;

                // use 2nd most frequent instead
                int[] sec = maxHeap.poll();
                res.append((char) sec[1]);

                if (--sec[0] > 0)
                    maxHeap.offer(sec);

                maxHeap.offer(first);
            } else {
                res.append((char) first[1]);

                if (--first[0] > 0)
                    maxHeap.offer(first);
            }
        }

        return res.toString();
    }
}