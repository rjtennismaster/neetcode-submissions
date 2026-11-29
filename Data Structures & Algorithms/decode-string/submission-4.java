class Solution {
    public String decodeString(String s) {
        ArrayDeque<StringBuilder> prevs = new ArrayDeque<>();
        ArrayDeque<Integer> counts = new ArrayDeque<>();

        StringBuilder curr = new StringBuilder();
        int k = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                k = (k * 10) + (c - '0');
            } else if (c == '[') {
                prevs.push(curr);
                counts.push(k);
                curr = new StringBuilder();
                k = 0;
            } else if (c == ']') {
                int times = counts.pop();
                StringBuilder prev = prevs.pop();
                
                for (int i = 0; i < times; i++) {
                    prev.append(curr.toString());
                }

                curr = prev;
            } else {
                curr.append(c);
            }
        }

        return curr.toString();
    }
}