class Solution {
    int[][] dirs;
    int rows;
    int cols;
    boolean[][] pac;
    boolean[][] atl;
    Queue<int[]> q;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        dirs = new int[][] {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};
        rows = heights.length;
        cols = heights[0].length;
        pac = new boolean[rows][cols];
        atl = new boolean[rows][cols];
        q = new ArrayDeque<>();

        // mark water flow

        for (int r = 0; r < rows; r++) {
            bfs(heights, r, 0, pac);
            bfs(heights, r, cols - 1, atl);
        }

        for (int c = 0; c < cols; c++) {
            bfs(heights, 0, c, pac);
            bfs(heights, rows - 1, c, atl);
        }

        List<List<Integer>> res = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pac[r][c] && atl[r][c])
                    res.add(List.of(r, c));
            }
        }

        return res;
    }

    private void dfs(int[][] heights, int r, int c, boolean[][] ocean) {
        if (ocean[r][c])
            return;

        ocean[r][c] = true;

        for (int[] d : dirs) {
            int nr = d[0] + r;
            int nc = d[1] + c;

            if (Math.min(nr, nc) >= 0 && nr < rows && nc < cols && heights[nr][nc] >= heights[r][c])
                dfs(heights, nr, nc, ocean);
        }
    }

    private void bfs(int[][] heights, int r, int c, boolean[][] ocean) {
        // e
        ocean[r][c] = true;
        q.offer(new int[] {r, c});

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int[] d : dirs) {
                int nr = d[0] + curr[0];
                int nc = d[1] + curr[1];

                if (Math.min(nr, nc) >= 0 && nr < rows && nc < cols && !ocean[nr][nc]
                    && heights[nr][nc] >= heights[curr[0]][curr[1]]) {
                    // e
                    ocean[nr][nc] = true;
                    q.offer(new int[] {nr, nc});
                }
            }
        }
    }
}
