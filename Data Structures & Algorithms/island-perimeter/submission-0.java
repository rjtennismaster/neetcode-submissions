class Solution {
    public int islandPerimeter(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1)
                    return dfs(grid, r, c);
            }
        }

        return 0;
    }

    private int dfs(int[][] grid, int r, int c) {
        // o
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] == 0)
            return 1;

        // v
        if (grid[r][c] == 2)
            return 0;

        // m
        grid[r][c] = 2;

        // c
        return dfs(grid, r + 1, c) + dfs(grid, r - 1, c) + dfs(grid, r, c + 1)
            + dfs(grid, r, c - 1);
    }
}