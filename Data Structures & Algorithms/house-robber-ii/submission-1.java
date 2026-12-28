class Solution {
    public int rob(int[] nums) {

        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }
        return Integer.max(
            maxAmount(nums, 0, n-2),
            maxAmount(nums, 1, n-1)
        );
        
    }

    public int maxAmount (int[] nums, int startIdx, int endIdx) {

        int n = nums.length;
        int [] memo = new int[n];

        memo[startIdx] = nums[startIdx];

        if (startIdx == endIdx) {
            return memo[endIdx];
        }

        memo[startIdx + 1] = Integer.max(memo[startIdx], nums[startIdx+1]);

        for (int i = startIdx + 2; i <=endIdx; i++) {
            memo[i] = Integer.max(memo[i-2] + nums[i], memo[i-1]);
        }

        return memo[endIdx];
    }
}
