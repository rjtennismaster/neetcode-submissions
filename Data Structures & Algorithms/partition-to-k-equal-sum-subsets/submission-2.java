class Solution {
    int[] buckets;
    int target;
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        
        for (int n : nums)
            sum += n;
        
        if (sum % k != 0)
            return false;
        
        target = sum / k;

        Arrays.sort(nums);
        reverse(nums);

        if (nums[0] > target)
            return false;
        
        buckets = new int[k];

        return backtrack(nums, 0);
    }

    private boolean backtrack(int[] nums, int idx) {
        if (idx == nums.length)
            return true;

        for (int i = 0; i < buckets.length; i++) {
            if (buckets[i] + nums[idx] > target)
                continue;
            
            if (i > 0 && buckets[i] == buckets[i - 1])
                continue;
            
            buckets[i] += nums[idx];
            if (backtrack(nums, idx + 1))
                return true;
            buckets[i] -= nums[idx];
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