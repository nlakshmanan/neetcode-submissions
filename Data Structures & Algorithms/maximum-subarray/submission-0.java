class Solution {
    public int maxSubArray(int[] nums) {
        
        //subarray with largest sum
        // [2,-3,4,-2,2,1,-1,4]
        // return the sum
        // Iterate through array 
        // localMaxSUm = 0
        // if an +ve integer, add to localMaxSum
        // if -ve integer, add to localMaxSum only if after adding localMaxSum is +ve, 
        //  because if localMaxSum become -ve than adding anything further to it would decrease. 
        // globalMaxSum -> update if localMaxSUm is greater than globalMaxSum

        //localMaxSUm = 8
        //globalMaxSum = 8

        int localMaxSum = 0 , globalMaxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                int optionA = localMaxSum + nums[i];
                int optionB = nums[i];
                localMaxSum = Integer.max(localMaxSum + nums[i], nums[i]);
            } else {
                localMaxSum = Integer.max(localMaxSum + nums[i], nums[i]);
            }

            globalMaxSum = Integer.max(globalMaxSum, localMaxSum);

        }

        return globalMaxSum;

    }
}
