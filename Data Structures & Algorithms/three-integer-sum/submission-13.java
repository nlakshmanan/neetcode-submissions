class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);
        List<List<Integer>>  ans = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (i != 0 && nums[i-1] == nums[i]) {
                continue;
            }
            int l = i + 1;
            int r = n - 1;
            int target = -1 * nums[i];
            //System.out.println(" l = " + l + " r = " + r);
            while ( l < r ) {
                int sum = nums[l] + nums[r];
                if (target == sum) {
                    List<Integer> subList = new ArrayList<>();
                    subList.add(nums[i]);
                    subList.add(nums[l]);
                    subList.add(nums[r]);
                    ans.add(subList);

                    //IMPORTANT -- THIS IS KEY -- INCREMENT DESPITE equality check to current    
                    l++;
                    r--;

                    //END-IMPORTANTs

                    while ( l < r && nums[l-1] == nums[l] ) {
                        l++;
                    }

                    while ( r > 0 && nums[r] == nums[r+1] ) {
                        r--;
                    }

          
                } else if (sum < target) {
                    l++;
                } else {
                    r--;
                }
            }

        }
        return ans;
    }
}
