class Solution {
    public int subarraySum(int[] nums, int k) {
        // sum, freq
        Map<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        map.put(0, 1);
        int res = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            int pastSum = prefixSum - k;

            if (map.containsKey(pastSum)) {
                res += map.get(pastSum);
            }

            map.merge(prefixSum, 1, Integer::sum);
        }

        return res;
    }
}