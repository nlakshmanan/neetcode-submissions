class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();

        int [] ans = new int[2];
        for(int i=0;i<nums.length;i++){
            int neededinputs = target-nums[i]; //index 0 = 7-3 = 4 ; index 1 = 7-4 = 3
            if(map.containsKey(neededinputs)){
                ans[0]=map.get(neededinputs);
                ans[1]=i;
                break;
            }else{
                map.put(nums[i],i); //3,0
            }

        }
    return ans;
    }
}
