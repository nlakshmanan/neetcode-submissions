class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] ans = new int[2];
        int n = numbers.length;
        int l = 0, r = n - 1;
        // 1 2 3 4
        // 0 1 2 3
        // l = 0, r = 3, 0 < 3
        while ( l < r) {
            int value = numbers[l] + numbers[r];
            if (value == target) {
                ans[0] = l + 1;
                ans[1] = r + 1;
                break;
            }
            if (value < target) {
                l++;
            } else {
                r--;
            }
        }
        return ans;
    }
}
