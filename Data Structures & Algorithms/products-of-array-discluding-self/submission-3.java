class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n = nums.length;
        int res[] = new int[n]; //1,1,2,8 // 1,2,4,6
         res[0]=1;

        for(int i=1;i<n;i++){
            res[i]=res[i-1] * nums[i-1]; //1
        }
        
        int postfix = 1;
        for(int i=n-1;i>=0;i--){
            res[i]=res[i]*postfix; //8*1 =8 ; 
            postfix = postfix*nums[i]; // 1*6 =6 ; 
        }
    return res;

    }
}  
