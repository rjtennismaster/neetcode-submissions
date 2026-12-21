class Solution {
    int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    int rows, cols;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        rows = heights.length;
        cols = heights[0].length;
        boolean[][] pac = new boolean[rows][cols];
        boolean[][] atl = new boolean[rows][cols];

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

    private void dfs(int[][] heights, int r, int c, boolean[][] visited) {
        // v
        if (visited[r][c])
            return;

        // m
        visited[r][c] = true;

        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];

            // c
            if (Math.min(nr, nc) >= 0 && nr < heights.length && nc < heights[0].length
                && heights[nr][nc] >= heights[r][c])
                dfs(heights, nr, nc, visited);
        }
    }

    private void bfs(int[][] heights, int r, int c, boolean[][] visited) {
        Queue<int[]> q = new ArrayDeque<>();
        visited[r][c] = true;
        q.offer(new int[] {r, c});

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int[] d : dirs) {
                int nr = curr[0] + d[0];
                int nc = curr[1] + d[1];

                if (Math.min(nr, nc) >= 0 && nr < rows && nc < cols && !visited[nr][nc]
                    && heights[nr][nc] >= heights[curr[0]][curr[1]]) {
                    visited[nr][nc] = true;
                    q.offer(new int[] {nr, nc});
                }
            }
        }
    }
}
