class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(nums);
        for (int i = 0; i< n; i++) {
            int target = -1 * nums[i];
            if ( i != 0 && nums[i] == nums[i-1]) {
                continue;
            }
            int left = i + 1;
            int right = n-1;
            while (left < right) {
                int sum = nums[left] + nums[right];
                if (sum == target) {
                    List<Integer> subArrayList = new ArrayList<>();
                    subArrayList.add(nums[i]); 
                    subArrayList.add(nums[left]); 
                    subArrayList.add(nums[right]); 
                    ans.add(subArrayList);
                    int numsLeft = nums[left];
                    while (left < n && numsLeft == nums[left]) {
                        left++;
                    }
                    int numsRight = nums[right];
                    while (right >= left && numsRight == nums[right]) {
                        right--;
                    }
                } else if ( sum  < target) {
                    left ++;

                } else {
                    right--;
                }
            }

            
        }
        return ans;

        
    }
}
