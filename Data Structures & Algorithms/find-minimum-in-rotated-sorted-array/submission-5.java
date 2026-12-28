class Solution {
    public int findMin(int[] nums) {
        int left = 0, right = nums.length-1;
        while(left<right){
            int middleElement = (right+left)/2;
            if(nums[middleElement]>=nums[right]){
                left = middleElement+1;
            }else if(nums[middleElement]<nums[right]){
                right = middleElement;
            }
        }
    return nums[left];
    }
}
