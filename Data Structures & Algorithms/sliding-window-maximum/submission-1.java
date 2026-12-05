class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        ArrayDeque<int[]> deque = new ArrayDeque<>();
        int l = 0;
        for (int r = 0; r < n; r++) {
            while (!deque.isEmpty() && deque.peekLast()[1] < nums[r]) deque.removeLast();
            deque.addLast(new int[]{r, nums[r]});
            if (r >= k - 1) {
                if (l > deque.peekFirst()[0]) {
                    deque.removeFirst();
                }
                res[r - k + 1] = deque.peekFirst()[1];
                l++;
            }
        }
        return res;
    }
}
