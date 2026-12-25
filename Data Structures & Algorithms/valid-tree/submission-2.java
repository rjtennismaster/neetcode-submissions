class Solution {
    int[] parent;
    public boolean validTree(int n, int[][] edges) {
        // edges should equal nodes - 1
        if (edges.length != n - 1)
            return false;
        
        parent = new int[n];
        
        for (int i = 0; i < n; i++)
            parent[i] = i;
        
        // see if edges are valid
        for (int[] edge : edges) {
            int a = find(edge[0]);
            int b = find(edge[1]);
            
            if (a == b)
                return false;
            
            // attach a to b
            parent[a] = b;
        }
        
        return true;
    }
    
    private int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        
        return parent[x];
    }
}
