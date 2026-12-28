class Solution {
    public boolean canJump(int[] nums) {
        // Tree
        // depth -> n
        // order of choice -> nums[i] -> 1000 
        // 1000^n (Brute force)
        // O(n) with memo -> wrong O(n^2)

        //This is greedy, why greedy ?
        //Jump to the one that can reach the last , otherwise do not jump.
        // Find the local optimal that can become the global optimal

        //You should aim for a solution with O(n) time and O(1) space, where n is the size of input array.

        /*
        greedy solution:
        int n = nums.length;
        int goal = n-1;
        // for 
        for (int i=n-2; i>=0; i--) {
            if (i + nums[i] >= goal) {
                goal = i;
            } 
        }

        return goal == 0 ?  true : false ;
        */

        int n = nums.length;
        boolean [] dp = new boolean[n];

        //bottom-up

        dp[n-1] = true;
        for (int i=n-2; i >=0; i--) {
            dp[i] = false;
            for (int j = 0; j<=nums[i] && (i+j) < n; j++) {
                if (dp[i+j]) {
                    dp[i] = true;
                }
            }
        }

        return dp[0];



        
    }
}
