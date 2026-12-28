class Solution {
    public int maxProfit(int[] prices) {

        int ans = 0;
        int n = prices.length;

        int buy = 0;
        for (int sell = 1; sell < n; sell++) {
            //buy on i = 0;
            // sell on 1;

            int profit = prices[sell] - prices[buy];
            ans = Integer.max(ans,profit);

            if (prices[buy] >  prices[sell]) { // you found a lower prices to buy;
                buy = sell;
            }
        }

        return ans;
    }
}
