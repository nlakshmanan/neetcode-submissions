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
        //System.out.println("target = " + target + " l = " + l + " r = " + r );
        while (l <= r) {
            int mid = (l + r) / 2;
            //System.out.println( " l = " + l + " r = " + r + " mid = " + mid);
            if (target == numbers[mid]) {
                return mid;
            } else if (numbers[mid] < target) {
                //System.out.println( " midvalue" + numbers[mid] + " target + " + target + " incrmenting l");
                l = mid + 1;
            } else {
                 //System.out.println( " midvalue + " + numbers[mid] + " target + " + target + " decrementing r");
                r = mid - 1;
            }
        }
        return Integer.MIN_VALUE;
    }
}
