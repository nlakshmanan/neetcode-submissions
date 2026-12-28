class Solution {
    public int change(int amount, int[] coins) {
        
        int rows = coins.length, cols = amount + 1;
        int [][] dp = new int[rows][cols];

        for (int row = rows - 1; row >= 0; row--) {
            for (int col = 0; col < cols; col++) {
                //int currAmount = amount-col-1; //0, 1, 2 ... amount
                if (col == 0) {
                    dp[row][col] = 1; //base case
                } else {
                    if (row + 1 < rows) {
                        dp[row][col] = dp[row + 1][col];  
                    }
                    if (col - coins[row] >= 0) { 
                        dp[row][col] += dp[row][col - coins[row]];
                    }
                }
            }
        }
        return dp[0][amount];
    }
}
