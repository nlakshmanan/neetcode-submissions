class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] ans = new int[2];
        int n = numbers.length;
        for (int i = 0; i<n; i++) {
            int x = search(target-numbers[i], numbers, i+1, n-1);
            if (x != Integer.MIN_VALUE) {
                ans[0] = i + 1;
                ans[1] = x + 1;
            }
        }
        return ans;
    }

    int search(int target, int[] numbers, int l, int r) {
        System.out.println("target = " + target + " l = " + l + " r = " + r );
        while (l <= r) {
            if (target == numbers[l]) {
                return l;
            } else if (target == numbers[r]) {
                return r;
            }
            l++;
            r--;
        }
        return Integer.MIN_VALUE;
    }
}
