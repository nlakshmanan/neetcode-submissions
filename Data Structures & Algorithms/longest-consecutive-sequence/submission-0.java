class Solution {
    public int longestConsecutive(int[] nums) {
        
        Set<Integer> set = new HashSet<>();

        for (int i=0; i<nums.length; i++) {
            set.add(nums[i]);
        }
        
        int maxCount = 0;

        for (int i=0; i<nums.length; i++) {
            int currCount = 0;
            if (!set.contains(nums[i] - 1)) {
                int x = nums[i]+1; 
                currCount = 1;
                while(set.contains(x)) {
                    x++;
                    currCount++;
                }
                if (currCount > maxCount) {
                    maxCount = currCount;
                }
            }
        }

        return maxCount;
    }
}
