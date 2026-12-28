class Solution {
    int[] parent;
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // email -> acct #
        Map<String, Integer> owners = new HashMap<>();

        for (int i = 0; i < n; i++) {
            List<String> acct = accounts.get(i);

            for (int j = 1; j < acct.size(); j++) {
                String email = acct.get(j);

                if (owners.containsKey(email))
                    union(i, owners.get(email));
                else
                    owners.put(email, i);
            }
        }

        // leader (acct#) -> emails list
        Map<Integer, List<String>> leaders = new HashMap<>();

        for (String email : owners.keySet()) {
            int leader = find(owners.get(email));

            leaders.computeIfAbsent(leader, k -> new ArrayList<>()).add(email);
        }

        // go through leaders, add the name first. then put their lists in a res.
        List<List<String>> res = new ArrayList<>();

        for (int leader : leaders.keySet()) {
            List<String> emails = leaders.get(leader);
            Collections.sort(emails);

            List<String> merged = new ArrayList<>();
            merged.add(accounts.get(leader).getFirst());
            merged.addAll(emails);
            res.add(merged);
        }

        return res;
    }

    void union(int a, int b) {
        parent[find(a)] = find(b);
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }
}