class Solution {
    public int rob(int[] nums) {

        int n = nums.length;
        int [] memo = new int[n];
        
        //Base case
        memo[0] = nums[0];
        if (n == 1) {
            return memo[0];
        }
        memo[1] = Integer.max(nums[0], nums[1]);

        //subproblem
        //memo[i] : maximum amount of money you can rob until ith house without alerting the police 
        
        for (int i = 2; i <n; i++) {
            memo[i] = Integer.max(memo[i-2] + nums[i], memo[i-1]);
        }

        //when to stop and return
        return memo[n-1];
    
    }
}
