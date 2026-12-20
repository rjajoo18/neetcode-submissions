class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] graph = new ArrayList[numCourses];
        for (int[] p : prerequisites) {
            if (graph[p[1]] == null) {
                graph[p[1]] = new ArrayList<>();
            }
            graph[p[1]].add(p[0]);
        }
        int[] state = new int[numCourses];
        List<Integer> list = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0) {
                if (!topSort(graph, state, list, i)) return new int[]{};
            }
        }
        int idx = 0;
        int[] res = new int[numCourses];
        while (!list.isEmpty()) {
            res[idx++] = list.removeFirst();
        }
        return res;
    }

    private boolean topSort(List<Integer>[] graph, int[] state, List<Integer> list, int curr) {
        state[curr] = 1;
        if (graph[curr] != null) {
            for (int nbr : graph[curr]) {
                if (state[nbr] == 1) return false;
                if (state[nbr] == 0) {
                    if (!topSort(graph, state, list, nbr)) return false;
                }
            }
        }
        state[curr] = 2;
        list.addFirst(curr);
        return true;
    }
}
