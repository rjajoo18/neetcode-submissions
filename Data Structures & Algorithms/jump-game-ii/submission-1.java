class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int l = 0, r = 0, farthest = 0;
        int res = 0;
        while (farthest < n - 1) {
            for (int i = l; i <= r; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }
            l = r + 1;
            r = farthest;
            res++;
        }
        return res;
        
    }
}
