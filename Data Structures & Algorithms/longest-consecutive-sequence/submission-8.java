class Solution {
    public int longestConsecutive(int[] nums) {
        
        HashSet<Integer> numsSet = new HashSet<>();
        int n = nums.length;

        for (int i = 0; i<n; i++) {
            numsSet.add(nums[i]);
        }

        int maxLen = 0;
        int currLen = 0;
        for (int i = 0; i<n; i++) {
            //check nums[i] - 1 in the set 
            if (!numsSet.contains(nums[i] - 1)) {
                currLen = 0; //new start
                int num = nums[i];
                while(numsSet.contains(num)) {
                    currLen++;
                    num++;
                }

                if (maxLen < currLen) {
                    maxLen = currLen;
                }
            }
        }

        return maxLen;
    }
}
