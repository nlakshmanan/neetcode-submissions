class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int n = nums.length;
        int ans=0;
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }

        for(int num:set){
            
            if(set.contains(num-1)!=true){
                int currentStreakLenght = 1;
                    while(set.contains(num+currentStreakLenght)){
                        currentStreakLenght++;
                    }
               ans= Integer.max(currentStreakLenght,ans);
            }
        }
    return ans;
    }
}
