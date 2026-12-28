class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        int [] ans = new int[2];
        for (int i = 0; i < nums.length; i++) {
            int neededNum = target - nums[i];
            if (map.containsKey(neededNum)) {
                ans[0] = map.get(neededNum);
                ans[1] = i;
            } else {
                map.put(nums[i], i);
            }
        }
        return ans;
    }
}
