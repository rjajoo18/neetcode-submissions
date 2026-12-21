class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] lot = new int[26];
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            lot[idx] = i;
        }
        int end = -1;
        int start = 0;
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int idx = c - 'a';
            end = Math.max(end, lot[idx]);
            if (i == end) {
                res.add(end - start + 1);
                start = end + 1;
            }
        }
        return res;
    }
}
