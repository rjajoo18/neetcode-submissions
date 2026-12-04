class Solution {

    private class DSU {
        private int[] parent;
        private int[] size;

        private DSU(int n) {
            parent = new int[n];
            size = new int[n];
            Arrays.fill(size, 1);
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        private int find(int u) {
            if (parent[u] == u) {
                return u;
            }
            parent[u] = find(parent[u]);
            return parent[u];
        }

        private boolean union(int u, int v) {
            int rootU = find(u);
            int rootV = find(v);

            if (rootU == rootV) return false;

            if (size[rootU] <= size[rootV]) {
                size[rootV] += size[rootU];
                size[rootU] = 0;
                parent[rootU] = rootV;
            } else {
                size[rootU] += size[rootV];
                size[rootV] = 0;
                parent[rootV] = rootU;
            }

            return true;
        }

        private int components() {
            int res = 0;
            for (int val : size) {
                if (val > 0) res++;
            }
            return res;
        }
    }

    public int countComponents(int n, int[][] edges) {
        DSU dsu = new DSU(n);
        for (int[] e : edges) {
            dsu.union(e[0], e[1]);
        }
        return dsu.components();
    }
}
