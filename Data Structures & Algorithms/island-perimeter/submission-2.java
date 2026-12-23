class Solution {
    int rows;
    int cols;
    int perimeter;

    /*
    public int islandPerimeter(int[][] grid) {
        rows = grid.length;
        cols = grid[0].length;
        perimeter = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    perimeter += 4;

                    // check above
                    if (r > 0 && grid[r - 1][c] == 1)
                        perimeter -= 2;

                    // check left
                    if (c > 0 && grid[r][c - 1] == 1)
                        perimeter -= 2;
                }
            }
        }

        return perimeter;
    }
    */

    public int islandPerimeter(int[][] grid) {
        rows = grid.length;
        cols = grid[0].length;

        // search for land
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
        if (Math.min(r, c) < 0 || r >= rows || c >= cols || grid[r][c] == 0)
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