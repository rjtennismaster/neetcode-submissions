class Solution {
    int[] parent;
    public int countComponents(int n, int[][] edges) {
        parent = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;
        
        int groups = n;

        for (int[] edge : edges) {
            int a = find(edge[0]);
            int b = find(edge[1]);

            if (a != b) {
                parent[a] = b;
                groups--;
            }
        }

        return groups;
    }

    private int find (int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        
        return parent[x];
    }
}
