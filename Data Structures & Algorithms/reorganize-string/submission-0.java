class Solution {
    public String reorganizeString(String s) {
        int[] counts = new int[26];
        int maxFreq = 0;

        for (char c : s.toCharArray()) {
            counts[c - 'a']++;
            maxFreq = Math.max(maxFreq, counts[c - 'a']);
        }

        if (maxFreq > (s.length() + 1) / 2)
            return "";

        // [count, charIdx], by biggest count
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        // load the heap w/ chars
        for (int i = 0; i < 26; i++) {
            if (counts[i] > 0)
                maxHeap.offer(new int[] {counts[i], i});
        }

        StringBuilder res = new StringBuilder();

        while (maxHeap.size() >= 2) {
            int[] first = maxHeap.poll();
            int[] sec = maxHeap.poll();

            res.append((char) (first[1] + 'a'));
            res.append((char) (sec[1] + 'a'));

            if (--first[0] > 0)
                maxHeap.offer(first);

            if (--sec[0] > 0)
                maxHeap.offer(sec);
        }

        if (!maxHeap.isEmpty())
            res.append((char) (maxHeap.poll()[1] + 'a'));

        return res.toString();
    }
}