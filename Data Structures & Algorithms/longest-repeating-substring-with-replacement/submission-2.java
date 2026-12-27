class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] count = new int[26];
        int res = 0;
        int l = 0, maxFreq = 0, len = 0;
        for (int r = 0; r < n; r++) {
            len = r - l + 1;
            int idx = s.charAt(r) - 'A';
            count[idx]++;
            if (count[idx] > maxFreq) {
                maxFreq = count[idx];
            }
            while (len - maxFreq > k) {
                len--;
                count[s.charAt(l++) - 'A']--;
            }
            if (len - maxFreq <= k) {
                res = Math.max(len, res);
            }
        }
        return res;
    }
}
