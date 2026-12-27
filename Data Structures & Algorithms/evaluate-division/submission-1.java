class Solution {
    public double[] calcEquation(
        List<List<String>> equations, double[] values, List<List<String>> queries) {
        // a -> [b -> a / b]
        Map<String, Map<String, Double>> graph = new HashMap<>();

        for (int i = 0; i < values.length; i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);

            graph.computeIfAbsent(a, k -> new HashMap<>()).put(b, values[i]);
            graph.computeIfAbsent(b, k -> new HashMap<>()).put(a, 1.0 / values[i]);
        }

        double[] res = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++)
            res[i] = bfs(graph, queries.get(i).get(0), queries.get(i).get(1));

        return res;
    }

    private double bfs(Map<String, Map<String, Double>> graph, String start, String end) {
        if (!graph.containsKey(start) || !graph.containsKey(end))
            return -1.0;

        Queue<String> q = new ArrayDeque<>();
        // node -> ratio
        Map<String, Double> ratios = new HashMap<>();
        ratios.put(start, 1.0);
        q.offer(start);

        while (!q.isEmpty()) {
            String curr = q.poll();

            if (curr.equals(end))
                return ratios.get(curr);

            for (var e : graph.get(curr).entrySet()) {
                String next = e.getKey();
                if (!ratios.containsKey(next)) {
                    ratios.put(next, ratios.get(curr) * e.getValue());
                    q.offer(next);
                }
            }
        }

        return -1.0;
    }
}
