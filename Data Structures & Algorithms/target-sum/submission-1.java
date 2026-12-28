class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return findTargetSumWaysHelper(nums, 0, 0, target, nums.length, new HashMap<>());
    }

    //Return the number of ways
    public int findTargetSumWaysHelper(int[] nums, int idx, int sum, int target, int n, HashMap<String,Integer> map) {
        //idx and sum are the varying
        if (idx == n && sum == target) {
            return 1;
        }

        if (idx == n) {
            return 0;
        }

        String key = idx + "-" + sum;
        if (map.containsKey(key)) {
            return map.get(key);
        }

        int waysPositive = findTargetSumWaysHelper(nums, idx+1, sum + nums[idx], target, n, map);
        int waysNegative = findTargetSumWaysHelper(nums, idx+1, sum - nums[idx], target, n, map);

        map.put(key, waysPositive + waysNegative);
        return map.get(key);

    }
}
