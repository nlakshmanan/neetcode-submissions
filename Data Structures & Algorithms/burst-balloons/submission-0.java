class Solution {
    public int maxCoins(int[] nums) {

        int n = nums.length;
        int [] numsNew = new int[n+2];
        numsNew[0] = 1;
        numsNew[n+1] = 1;
        for (int i=0; i<n; i++) {
            numsNew[i+1] = nums[i];
        }
        n = n+2;
        return maxCoinsHelper(numsNew,n, 1, n-2, new HashMap<>());
    }

    int maxCoinsHelper(int[] nums,int n, int l, int r, HashMap<String,Integer> dp) {

        if (l > r) {
            return 0;
        } 

        String key = l + "-" + r;
        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        int ans = 0;
        for (int i = l; i<=r; i++) {
            ans = Integer.max(ans, 
            nums[l-1] * nums[i] * nums[r+1] 
            + maxCoinsHelper(nums, n, i+1, r, dp)
            + maxCoinsHelper(nums, n, l, i-1, dp)
            );
        }

        dp.put(key,ans);
        return ans;

    }
}
