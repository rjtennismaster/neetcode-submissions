class Solution {
    public int openLock(String[] deadends, String target) {
        // implicit graph, bfs
        Set<String> visited = new HashSet<>(List.of(deadends));
        if (visited.contains("0000"))
            return -1;

        Queue<String> q = new ArrayDeque<>();
        visited.add("0000");
        q.offer("0000");

        int turns = 0;

        while (!q.isEmpty()) {
            int levelSize = q.size();

            for (int i = 0; i < levelSize; i++) {
                String curr = q.poll();

                if (curr.equals(target))
                    return turns;
                
                // kid combos
                for (String kid : combos(curr)) {
                    if (visited.add(kid))
                        q.offer(kid);
                }
            }
            turns++;
        }

        return -1;
    }

    private List<String> combos(String curr) {
        List<String> res = new ArrayList<>();
        char[] canvas = curr.toCharArray();

        for (int i = 0; i < curr.length(); i++) {
            // save curr
            char orig = canvas[i];
            int digit = canvas[i] - '0';
            // + 1, i + step + n % n
            canvas[i] = (char) ((digit + 1) % 10 + '0');
            res.add(new String(canvas));
            
            canvas[i] = (char) ((digit + 9) % 10 + '0');
            res.add(new String(canvas));

            canvas[i] = orig;
        }

        return res;
    }
}