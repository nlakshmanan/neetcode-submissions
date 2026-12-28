class Solution {
    public int search(int[] nums, int target) {
        
        int l = 0, r = nums.length - 1;
        /*FAQs

        (Q) Is the right pointer to be init to n or n-1?
        - to n-1 since l<=r , if element not present in next iteration 
        it will be updated to go beyond r.
        */

        while (l <= r) {
            int mid = (l + r)/2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return -1;
    }
}
