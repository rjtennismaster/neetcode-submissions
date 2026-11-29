class Solution {
    public int majorityElement(int[] nums) {
        int maj = nums.length / 2;
        Map<Integer, Integer> seen = new HashMap<>();

        for (int num : nums) {
            if (seen.merge(num, 1, Integer::sum) > maj) {
                return num;
            }
        }

        return -1;
    }
}