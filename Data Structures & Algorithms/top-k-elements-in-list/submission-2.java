class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        ArrayList<Integer>[] buckets = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            buckets[i] = new ArrayList<>();
        }
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            int key = e.getKey(), val = e.getValue();
            buckets[val].add(key);
        }
        int[] res = new int[k];
        int idx = 0;
        for (int i = n; i >= 0; i--) {
            int size = buckets[i].size();
            if (size > 0) {
                for (int j = 0; j < size; j++) {
                    res[idx++] = buckets[i].get(j);
                }
                if (idx == k) break;
            }
        }
        return res;
    }
}
