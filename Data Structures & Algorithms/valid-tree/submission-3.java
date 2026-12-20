class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (n != edges.length + 1) return false;
        List<Integer>[] graph = new ArrayList[n];
        for (int[] edge : edges) {
            if (graph[edge[0]] == null) {
                graph[edge[0]] = new ArrayList<>();
            }
            if (graph[edge[1]] == null) {
                graph[edge[1]] = new ArrayList<>();
            }
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }
        int[] state = new int[n];
        if (!dfs(graph, state, 0, -1)) return false;
        for (int a : state) {
            if (a != 2) return false;
        }
        return true;
    }

    private boolean dfs(List<Integer>[] graph, int[] state, int curr, int parent) {
        state[curr] = 1;
        if (graph[curr] != null) {
            for (int nbr : graph[curr]) {
                if (nbr == parent) continue;
                if (state[nbr] == 1) return false;
                else if (state[nbr] == 0) {
                    if (!dfs(graph, state, nbr, curr)) return false;
                }
            }
        }
        state[curr] = 2;
        return true;
    }
}
