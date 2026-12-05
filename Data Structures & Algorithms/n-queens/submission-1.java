class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        boolean[] cols = new boolean[n];
        boolean[] posDiag = new boolean[2 * n];
        boolean[] negDiag = new boolean[2 * n];

        dfs(res, new ArrayList<>(), 0, n, cols, posDiag, negDiag);
        return res;
    }

    private void dfs(List<List<String>> res, List<String> curr, int r, int n, boolean[] cols, boolean[] posDiag, boolean[] negDiag) {
        if (r == n) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for (int c = 0; c < n; c++) {
            if (cols[c] || posDiag[r + c] || negDiag[r - c + n]) continue;

            curr.add(constructRow(n, c));
            cols[c] = true;
            posDiag[r + c] = true;
            negDiag[r - c + n] = true;

            dfs(res, curr, r + 1, n, cols, posDiag, negDiag);

            curr.remove(curr.size() - 1);
            cols[c] = false;
            posDiag[r + c] = false;
            negDiag[r - c + n] = false;
        }
    }

    private String constructRow(int n, int idx) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < idx; i++) {
            sb.append('.');
        }
        sb.append('Q');
        for (int i = idx + 1; i < n; i++) {
            sb.append('.');
        }
        return sb.toString();
    }
}
