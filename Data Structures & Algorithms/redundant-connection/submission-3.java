class Solution {

    private class DSU {

        private int[] roots;
        private int[] size;

        private DSU(int n) {
            roots = new int[n + 1];
            size = new int[n + 1];

            for (int i = 1; i <= n; i++) {
                roots[i] = i;
                size[i] = 1;
            }
        }

        private int find(int x) {
            if (roots[x] == x) return x;
            roots[x] = find(roots[x]);
            return roots[x];
        }

        private boolean union(int u, int v) {
            int rU = find(u), rV = find(v);
            if (rU == rV) return false;
            if (size[rU] <= size[rV]) {
                roots[rU] = rV;
                size[rV] += size[rU];
                size[rU] = 0;
            } else {
                roots[rV] = rU;
                size[rU] += size[rV];
                size[rV] = 0;
            }
            return true;
        }

    }

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        DSU dsu = new DSU(n);
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            if (!dsu.union(u, v)) {
                return edge;
            }
        }
        return new int[]{};
    }
    
}