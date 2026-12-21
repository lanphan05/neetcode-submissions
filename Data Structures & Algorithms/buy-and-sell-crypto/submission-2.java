class Solution {
    public int maxProfit(int[] prices) {
        int left = 0, right = 1;
        int max = 0;
        while (right < prices.length) {
            int profit = prices[right] - prices[left];
            if(profit > max) {
                max = profit;
            }
            if(prices[left] > prices[right]) {
                left = right;
            }
            right++;
        }
        return max;
    }
}
