class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int[] ways = new int[1];
        findTargetSumWaysHelper(nums, 0, 0, target, nums.length, ways, new HashMap<>());
        return ways[0];
    }

    public void findTargetSumWaysHelper(int[] nums, int idx, int sum, int target, int n, int[] ways, HashMap<String,Integer> map) {
        //idx and sum are the varying
        if (idx == n && sum == target) {
            ways[0]++;
            return;
        }

        if (idx == n) {
            return;
        }

        /*String key = idx + "-" + sum;
        if (map.containsKey(key)) {
            return map.get(key);
        }*/

        findTargetSumWaysHelper(nums, idx+1, sum + nums[idx], target, n, ways, map);
        findTargetSumWaysHelper(nums, idx+1, sum - nums[idx], target, n, ways, map);


    }
}
