class Solution {
    public int findMin(int[] nums) {
        /*
        [3,4,5,6,1,2]
        Intution:
        (1) If the nums[mid] < nums[right] , we search the left for the smallest element 
        including mid. 
        (2) Otherwise we right of the array, excluding mid.

        In above example,
        l = 0 , r = 5, mid = 2 -> search right of array 
        l = 3, r = 5, mid = 4 -> search left of the array -> l = 3, r = 4
        l = 3, r = 4, mid = 3 -> search right of array -> l = 4, r = 4
        return left
        */

        int l = 0, r = nums.length - 1;
        while ( l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < nums[r]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return nums[l];
    }
}
