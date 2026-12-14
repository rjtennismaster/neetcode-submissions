class Solution {
    String[] MAP = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    List<String> res;
    StringBuilder path;

    public List<String> letterCombinations(String digits) {
        res = new ArrayList<>();

        if (digits.isEmpty())
            return res;

        path = new StringBuilder();

        backtrack(digits, 0);

        return res;
    }

    private void backtrack(String digits, int idx) {
        if (idx == digits.length()) {
            res.add(path.toString());
            return;
        }

        String letters = MAP[digits.charAt(idx) - '0'];

        for (char c : letters.toCharArray()) {
            path.append(c);
            backtrack(digits, idx + 1);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
