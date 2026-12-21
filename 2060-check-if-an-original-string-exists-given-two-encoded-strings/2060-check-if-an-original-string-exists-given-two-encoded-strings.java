class Solution {
    private char[] a, b;
    private boolean[] seen;
    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        seen = new boolean[41 * 41 * 2000];
        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int d) {  
        int n = a.length, m = b.length;
        if (i == n && j == m) return d == 0;
        int key = (i * 41 + j) * 2000 + d + 999;
        if (seen[key]) return false;
        seen[key] = true;
        if (d <= 0 && i < n && a[i] <= '9') {
            for (int k = i, v = 0; k < n && a[k] <= '9'; k++) {
                v = v * 10 + a[k] - '0';
                if (dfs(k + 1, j, d + v)) return true;
            }
            return false;
        }
        if (d >= 0 && j < m && b[j] <= '9') {
            for (int k = j, v = 0; k < m && b[k] <= '9'; k++) {
                v = v * 10 + b[k] - '0';
                if (dfs(i, k + 1, d - v)) return true;
            }
            return false;
        }
        if (d > 0) return j < m && dfs(i, j + 1, d - 1);
        if (d < 0) return i < n && dfs(i + 1, j, d + 1);
        return i < n && j < m && a[i] == b[j] && dfs(i + 1, j + 1, 0);
    }
}