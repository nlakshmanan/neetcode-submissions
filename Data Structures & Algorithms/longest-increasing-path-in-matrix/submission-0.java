class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                ans = Integer.max(ans,dfs(matrix, dp, m, n, i, j));
            }
        }
        return ans;
    }

    //do dfs from a path and store it in a memo

    public int dfs (int[][] matrix, int[][] dp, int m, int n, int i, int j) {
        if (i >= m || j >= n) {
            return 0;
        }
        if (dp[i][j] != 0) {
            return dp[i][j];
        }

        int dir[][] = new int[][]{{0,1},{1,0}, {-1,0}, {0,-1}};
        int lengthIncreasingPath = 1;
        for (int[] d : dir) {
            int r = i + d[0];
            int c = j + d[1];
            if ( r >= 0 && c >= 0 && r < m && c < n && matrix[r][c] > matrix[i][j]) {
                int pathLen = dfs(matrix, dp, m, n, r, c);
                lengthIncreasingPath = Integer.max(lengthIncreasingPath, 1+pathLen);
            }
        }
        dp[i][j] = lengthIncreasingPath;
        return lengthIncreasingPath;
    }
}
