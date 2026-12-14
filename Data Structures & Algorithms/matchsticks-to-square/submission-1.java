class Solution {
    int[] sides;
    public boolean makesquare(int[] matchsticks) {
        long sum = 0;
        for (int m : matchsticks)
            sum += m;
        
        if (sum % 4 != 0)
            return false;
        
        int target = (int) sum / 4;

        Arrays.sort(matchsticks);
        reverse(matchsticks);

        if (matchsticks[0] > target)
            return false;

        sides = new int[4];
        
        return backtrack(matchsticks, 0, target);
    }

    private boolean backtrack(int[] sticks, int idx, int target) {
        if (idx == sticks.length) {
            return true;
        }

        for (int i = 0; i < 4; i++) {
            if (sticks[idx] + sides[i] > target)
                continue;
            if (i > 0 && sides[i] == sides[i - 1])
                continue;
            sides[i] += sticks[idx];
            if (backtrack(sticks, idx + 1, target))
                return true;
            sides[i] -= sticks[idx]; 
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