class Solution {
    public String minWindow(String s, String t) {
        int sLen = s.length(), tLen = t.length();
        int[] ctsS = new int[58];
        int[] ctsT = new int[58];
        int have = 0, need = 0;
        for (int i = 0; i < tLen; i++) {
            ctsT[t.charAt(i) - 'A']++;
            if (ctsT[t.charAt(i) - 'A'] == 1) need++;
        }
        int l = 0, start = -1, len = 1000000;
        for (int r = 0; r < sLen; r++) {
            char c = s.charAt(r);
            ctsS[c - 'A']++;
            if (ctsS[c - 'A'] == ctsT[c - 'A']) have++;
            while (have == need) {
                char cLeft = s.charAt(l);
                if (--ctsS[cLeft - 'A'] < ctsT[cLeft - 'A']){
                    have--;
                    if (r - l + 1 < len) {
                        len = r - l + 1;
                        start = l;
                    }
                }
                l++;
            }
        }
        return start == -1 ? "" : s.substring(start, start + len);
    }
}
