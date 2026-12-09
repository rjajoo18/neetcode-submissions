class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length, distinct = 0;
        if (n % groupSize != 0) return false;
        int[] freq = new int[1001];
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int h : hand) {
            if (freq[h] == 0) {
                pq.offer(h);
                distinct++;
            }
            freq[h]++;
        }
        int currMin = pq.peek();
        while (distinct > 0) {
            for (int i = currMin; i < currMin + groupSize; i++) {
                if (freq[i] == 0) return false;
                freq[i]--;
                if (freq[i] == 0) {
                    distinct--;
                }
            }
            while (currMin <= 1000 && freq[currMin] == 0) {
                pq.poll();
                currMin++;
            }
        }
        return true;
    }
}
