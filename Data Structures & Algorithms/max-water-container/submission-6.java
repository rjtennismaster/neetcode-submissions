class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        int l = 0;
        int r = heights.length - 1;

        while (l < r) {
            int width = r - l;
            int height = Math.min(heights[r], heights[l]);
            int area = width * height;

            max = Math.max(max, area);

            if (heights[l] <= heights[r]) {
                l++;
            } else {
                r--;
            }
        }

        return max;
    }
}
