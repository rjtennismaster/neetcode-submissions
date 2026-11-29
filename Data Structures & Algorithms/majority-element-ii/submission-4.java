class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int cand1 = 0, cand2 = 0;
        int num1 = 0, num2 = 0;

        for (int num : nums) {
            if (num == cand1) {
                num1++;
            } else if (num == cand2) {
                num2++;
            } else if (num1 == 0) {
                cand1 = num;
                num1 = 1;
            } else if (num2 == 0) {
                cand2 = num;
                num2 = 1;
            } else {
                num1--;
                num2--;
            }
        }

        num1 = 0;
        num2 = 0;

        for (int num : nums) {
            if (num == cand1) {
                num1++;
            } else if (num == cand2) {
                num2++;
            }
        }

        List<Integer> res = new ArrayList<>();

        if (num1 > nums.length / 3)
            res.add(cand1);
        if (num2 > nums.length / 3)
            res.add(cand2);

        return res;
    }
}