class Solution {
    List<List<String>> res;
    List<String> path;

    public List<List<String>> partition(String s) {
        res = new ArrayList<>();
        path = new ArrayList<>();

        backtrack(s, 0);

        return res;    
    }

    private void backtrack(String s, int start) {
        if (start == s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int end = start; end < s.length(); end++) {
            if (!isPalindrome(s, start, end))
                continue;
            
            path.add(s.substring(start, end + 1));
            backtrack(s, end + 1);
            path.removeLast();
        }
    }

    private boolean isPalindrome(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r))
                return false;
            
            l++;
            r--;
        }

        return true;
    }
}
