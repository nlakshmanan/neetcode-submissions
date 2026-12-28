class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer,Integer> map = new HashMap<>();

        int n = nums.length;
        int ans[] = new int[2];
        for(int i=0;i<n;i++){
            int needednum = target-nums[i]; //7-3 =4 ; 7-4 = 3
            if(map.containsKey(needednum)){
                ans[0]=map.get(needednum); //0
                ans[1]=i; //1
                break;
            }else{
                map.put(nums[i],i); //3,0
            }
        }
    return ans;
    }
}
