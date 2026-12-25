class Solution {
    public int maxSubArray(int[] nums) {
        int curr = 0, max = Integer.MIN_VALUE;
        for (int num : nums) {
            if (curr + num < num) {
                curr = 0;
            }
            curr += num;
            max = Math.max(curr, max);
        }
        return max;
    }
}
