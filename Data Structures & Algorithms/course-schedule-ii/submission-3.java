class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];
        
        for (int[] pre : prerequisites) {
            graph.get(pre[1]).add(pre[0]);
            indegree[pre[0]]++;
        }

        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        int[] order = new int[numCourses];
        int taken = 0;

        while (!q.isEmpty()) {
            int curr = q.poll();
            order[taken++] = curr;

            for (int kid : graph.get(curr)) {
                if (--indegree[kid] == 0)
                    q.offer(kid);
            }
        }

        return taken == numCourses ? order : new int[] {};
    }
}
