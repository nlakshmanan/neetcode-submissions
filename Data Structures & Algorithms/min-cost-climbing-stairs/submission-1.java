class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int [] memo = new int[n];
        //memo[i] : minimum cost to reach the top of the staircase from step i. 
        memo[n-1] = cost[n-1];
        memo[n-2] = cost[n-2];

        for (int i = n-3; i >= 0; i--) {
            memo[i] = Integer.min(memo[i+1], memo[i+2]) + cost[i];
        }
        return Integer.min(memo[0],memo[1]);
    }
}
