class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int maxA = 0;
        
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    maxA = Math.max(maxA, dfs(grid, r, c));
                }
            }
        }
        
        return maxA;
    }
    
    private int dfs(int[][] grid, int r, int c) {
        // o v
        if (Math.min(r, c) < 0 || r >= grid.length || c >= grid[0].length
        || grid[r][c] == 0)
            return 0;
        
        // m
        grid[r][c] = 0;
        
        // c
        return 1 + dfs(grid, r + 1, c) 
                + dfs(grid, r - 1, c) 
                + dfs(grid, r, c + 1) 
                + dfs(grid, r, c - 1);
    }
}
