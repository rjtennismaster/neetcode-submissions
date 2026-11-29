class Solution {
    public int[] sortArray(int[] nums) {
        int[] temp = new int[nums.length];
        mergeSort(0, nums.length - 1, temp, nums);
        return nums;
    }

    private void mergeSort(int l, int r, int[] temp, int[] nums) {
        if (l >= r) {
            return;
        }

        int mid = l + (r - l) / 2;

        mergeSort(l, mid, temp, nums);
        mergeSort(mid + 1, r, temp, nums);

        merge(l, mid, r, temp, nums);
    }

    private void merge(int l, int mid, int r, int[] temp, int[] nums) {
        for (int i = l; i <= r; i++) {
            temp[i] = nums[i];
        }

        int i = l;
        int k = l;
        int j = mid + 1;

        while (i <= mid && j <= r) {
            if (temp[i] <= temp[j]) {
                nums[k++] = temp[i++];
            } else {
                nums[k++] = temp[j++];
            }
        }

        while (i <= mid) {
            nums[k++] = temp[i++];
        }
    }
}