class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        //binary search, return the lower bound of h

        int minRate = 1, maxRate = 0;
        for (int i=0; i<piles.length; i++) {
            maxRate = Integer.max(piles[i], maxRate);
        }


        int optimalRate = maxRate;
        int optimalTime = timeToEat(piles, maxRate);
        int ans = -1;
        while ( minRate <= maxRate) {
            int currRate = minRate + (maxRate-minRate)/2;
            optimalTime = timeToEat(piles, currRate);
            optimalRate = currRate;
            System.out.print("MinRate =  " + minRate + "  MaxRate = " + maxRate);
            System.out.println(" currRate =  " + currRate + "  currTime = " + optimalTime + " ");
            if (optimalTime <= h) { //number of hours increases than required, the rate should increase
                ans = optimalRate;
                maxRate = currRate - 1;
            } else {
                minRate = currRate + 1;
            } 
        }

        return ans;
    }

    public int timeToEat(int[] piles, int k) {
        int ret = 0;
        for (int i = 0; i < piles.length; i++) {
                if (piles[i] < k) {
                    ret += 1;
                } else {
                    ret += piles[i]/k;
                    if (piles[i] % k != 0) {
                        ret += 1;
                    }
                }            
        }
        return ret;
    }
}
