class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int buyPrice = prices[0];
        int profit = 0;
        for(int i=0; i<n; i++) {
            int currentPrice = prices[i];
            if(currentPrice <= buyPrice) {
                buyPrice = currentPrice;
            }
            else {
                int temp = currentPrice - buyPrice;
                if(temp > profit) profit = temp;
            }
        }

        return profit;
    }
}
