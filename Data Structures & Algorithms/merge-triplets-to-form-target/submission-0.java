class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        List<Integer> candidates = new ArrayList<>();
        for (int i = 0; i < triplets.length; i++) {
            int[] t = triplets[i];
            if (t[0] <= target[0] && t[1] <= target[1] && t[2] <= target[2]) candidates.add(i);
        }
        boolean first = false, second = false, third = false;
        for (int c : candidates) {
            int[] t = triplets[c];
            if (t[0] == target[0]) first = true;
            if (t[1] == target[1]) second = true;
            if (t[2] == target[2]) third = true;
        }
        return (first && second && third);
    }
}
