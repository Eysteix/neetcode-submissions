class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - minPrice;
            if (profit > maxProfit) {
                maxProfit = profit;
            };
            minPrice = minPrice > prices[i] ? prices[i] : minPrice;
        };
        return maxProfit;
    }
}
