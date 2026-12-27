class Solution {

    public boolean isMatch(String s, String p) {
        int sLen = s.length();
        int pLen = p.length();
        boolean[][] dp = new boolean[sLen + 1][pLen + 1];

        // Base cases
        for (int i = 0; i < sLen; i++) {
            dp[i][pLen] = false;
        }
        dp[sLen][pLen] = true;
        for (int j = pLen - 1; j >= 0; j--) {
            if (p.charAt(j) == '*') continue;
            if (j < pLen - 1) {
                dp[sLen][j] = (p.charAt(j + 1) == '*') ? dp[sLen][j + 2] : false;
            }
        }
        
        // Loop
        for (int i = sLen - 1; i >= 0; i--) {
            for (int j = pLen - 1; j >= 0; j--) {
                if (j < pLen - 1 && p.charAt(j + 1) == '*') {
                    if (p.charAt(j) == s.charAt(i) || p.charAt(j) == '.') {
                        dp[i][j] = dp[i + 1][j];
                    }
                    dp[i][j] = dp[i][j] || dp[i][j + 2];
                } else {
                    if (p.charAt(j) == s.charAt(i) || p.charAt(j) == '.') {
                        dp[i][j] = dp[i + 1][j + 1];
                    } else {
                        dp[i][j] = false;
                    }
                }
            }
        }
        return dp[0][0];
    }
}
