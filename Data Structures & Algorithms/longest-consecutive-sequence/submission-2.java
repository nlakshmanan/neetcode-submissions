class Solution {
    public int longestConsecutive(int[] nums) {
        
        Set<Integer> set = new HashSet<>();
        int ans = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            set.add(nums[i]);
        }

        for (int num : set) {
            if (set.contains(num - 1) != true) {
                //new streak

                int currStreakLength = 1;
                while (set.contains(num + currStreakLength)) {
                    currStreakLength ++;
                }

                ans = Integer.max(currStreakLength, ans);
            }
        }

        return ans;
    }
}
