class Solution {
    public List<Integer> partitionLabels(String s) {
        int n = s.length();
        int[][] intervals = new int[26][2];
        for (int i = 0; i <= 25; i++) {
            Arrays.fill(intervals[i], -1);
        }
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (intervals[c - 'a'][0] == -1) {
                intervals[c - 'a'][0] = i;
            }
        }
        for (int i = n - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if (intervals[c - 'a'][1] == -1) {
                intervals[c - 'a'][1] = i;
            }
        }
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<Integer> res = new ArrayList<>();
        int start = -1;
        int[] curr = new int[0];
        for (int i = 0; i < intervals.length; i++) {
            if (Arrays.equals(intervals[i], new int[]{-1, -1})) continue;
            curr = intervals[i];
            start = i;
            break;
        }
        for (int i = start + 1; i < intervals.length; i++) {
            if (intervals[i][0] > curr[1]) {
                res.add(curr[1] - curr[0] + 1);
                curr = intervals[i];
            } else {
                curr = new int[]{curr[0], Math.max(curr[1], intervals[i][1])};
            }
        }
        res.add(curr[1] - curr[0] + 1);
        return res;
    }
}
