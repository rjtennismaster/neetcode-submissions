class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n == 1)
            return List.of(0);

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());

        int[] degree = new int[n];

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);

            degree[edge[0]]++;
            degree[edge[1]]++;
        }

        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (degree[i] == 1)
                q.offer(i);
        }

        int remaining = n;
        while (remaining > 2) {
            int levelSize = q.size();
            remaining -= levelSize;

            for (int i = 0; i < levelSize; i++) {
                int leaf = q.poll();

                for (int next : graph.get(leaf)) {
                    if (--degree[next] == 1)
                        q.offer(next);
                }
            }
        }

        return new ArrayList<>(q);
    }
}