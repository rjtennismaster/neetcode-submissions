class Solution {
    List<String> res;
    StringBuilder path;

    public List<String> generateParenthesis(int n) {
        res = new ArrayList<>();
        path = new StringBuilder();

        backtrack(n, 0, 0);
        return res;    
    }

    private void backtrack(int n, int open, int closed) {
        if (path.length() == 2 * n) {
            res.add(path.toString());
            return;
        }

        if (open < n) {
            path.append("(");
            backtrack(n, open + 1, closed);
            path.deleteCharAt(path.length() - 1);
        }

        if (closed < open) {
            path.append(")");
            backtrack(n, open, closed + 1);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
