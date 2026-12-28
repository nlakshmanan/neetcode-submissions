class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1, r = 0, ans = 0;
        for (int i=0; i<piles.length; i++) {
            r = Integer.max(piles[i], r);
        }

        while (l<=r) {
            int m = l + (r-l)/2;
            int val = time(piles, m);
            if (val <= h) {
                ans = m;
                r = m-1;
            } else {
                l = m + 1;
            }
        }

        return ans;
    }

    public int time(int[] piles, int rate) {
        int ans = 0;
        for (int i=0; i<piles.length; i++) {
            ans += (int) Math.ceil(piles[i]/(double)rate);
        }
        return ans;
    }
}
