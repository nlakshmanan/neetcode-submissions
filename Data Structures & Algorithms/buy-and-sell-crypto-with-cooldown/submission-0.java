class Solution {
    public int maxProfit(int[] prices) {
        return maxProfitHelper(prices, 0, true, prices.length, new HashMap<>());
        
    }

    public int maxProfitHelper(int[] prices, int i, boolean isBuy, int n, HashMap<String,Integer> dp) {
        if (i >= n) {
            return 0;
        }


        String key =  i + "-" + isBuy;

        if (dp.containsKey(key)) {
            return dp.get(key);
        }
        //currently cooldown. 
        int cooldown = maxProfitHelper(prices, i+1, isBuy, n, dp);
        int max = 0;
        //your current state is buying
        if (isBuy) {
            //next state is not buying (either cooldown / sell) and you are accounting for 
            //buying now.
            int buy = maxProfitHelper(prices, i+1, !isBuy, n, dp) - prices[i];
            //the current state is cooldown and you are buying next.
            //Hence not accounting for -prices[i]
            dp.put(key,Integer.max(cooldown,buy));
        } else {
            //currently you are selling, adding the price. If you sell now, you can buy only after 
            //1 day do i+2. 
            int sell = maxProfitHelper(prices, i+2, !isBuy, n, dp) + prices[i];
            dp.put(key,Integer.max(cooldown,sell));
        }
        return dp.get(key);
    }
}
