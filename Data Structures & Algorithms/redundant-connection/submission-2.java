class Solution {
    int[] parent;
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n + 1];

        for (int i = 1; i <= n; i++)
            parent[i] = i;

        for (int[] edge : edges) {
            int a = find(edge[0]);
            int b = find(edge[1]);

            if (a == b)
                return edge;

            parent[a] = b;
        }

        return new int[] {};
    }

    private int find (int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        
        return parent[x];
    }
}
