class Solution {
    public boolean canPartition(int[] nums) {
        Set<Integer>  sum = new HashSet<>();
        int n = nums.length;
        int total = 0;
        for (int i=0; i<nums.length; i++) {
            total += nums[i];
        }
        return helper(nums, 0, 0, n, total);
    }

    public boolean helper(int[] nums, int i, int currSum, int n, int totalSum) {

        //You are looking for a subset that sums to exactly half of the total sum.
        if (currSum == totalSum - currSum) {
            return true;
        }

        if (i >= n) {
            return false;
        }

        //include
        boolean includeResult = helper(nums, i+1, currSum + nums[i], n , totalSum);
        if (includeResult) {
            return includeResult;
        }

        //exclude
        boolean excludeResult = helper(nums, i+1, currSum, n, totalSum);
        

        return excludeResult;
    }
}
