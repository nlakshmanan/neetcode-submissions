class Solution {
    public int search(int[] nums, int target) {
        
        int l = 0, r = nums.length - 1, n = nums.length;

        while (l < r) {
            int mid = l + (r - l)/2;
            if (nums[mid] < nums[r]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        int pivot = l;
        System.out.println (" pivot = " + pivot);
        if ( nums[pivot] <= target && target <= nums[n-1]) {
            l = pivot;
            r = n-1;
        } else {
            l = 0;
            r = pivot - 1;
        }

        while (l <= r) {
            
            int mid = l + (r-l)/2;
            System.out.println (" l = " + l + " r = " + r + " mid = " + mid);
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
