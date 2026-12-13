class Solution {
    int[] sides;
    int target;

    public boolean makesquare(int[] matchsticks) {
        // sum divisble by 4
        long sum = 0;
        for (int m : matchsticks) sum += m;

        if (sum % 4 != 0)
            return false;

        // side length
        target = (int) sum / 4;

        // big sticks first
        Arrays.sort(matchsticks);
        reverse(matchsticks);

        sides = new int[4];

        return backtrack(matchsticks, 0);
    }

    private boolean backtrack(int[] sticks, int idx) {
        if (idx == sticks.length) {
            return true;
        }

        for (int s = 0; s < 4; s++) {
            // stick too big
            if (sides[s] + sticks[idx] > target)
                continue;

            // dupe side
            if (s > 0 && sides[s] == sides[s - 1])
                continue;

            // choose
            sides[s] += sticks[idx];
            if (backtrack(sticks, idx + 1)) {
                return true;
            }
            sides[s] -= sticks[idx];
        }

        return false;
    }

    private void reverse(int[] arr) {
        for (int l = 0, r = arr.length - 1; l < r; l++, r--) {
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
        }
    }
}