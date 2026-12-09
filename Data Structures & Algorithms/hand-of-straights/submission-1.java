class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length, distinct = 0, currMin = 1001;
        if (n % groupSize != 0) return false;
        int[] freq = new int[1001];
        for (int h : hand) {
            if (freq[h] == 0) {
                distinct++;
            }
            if (h < currMin) currMin = h;
            freq[h]++;
        }
        while (distinct > 0) {
            for (int i = currMin; i < currMin + groupSize; i++) {
                if (freq[i] == 0) return false;
                freq[i]--;
                if (freq[i] == 0) {
                    distinct--;
                }
            }
            while (currMin <= 1000 && freq[currMin] == 0) {
                currMin++;
            }
        }
        return true;
    }
}
