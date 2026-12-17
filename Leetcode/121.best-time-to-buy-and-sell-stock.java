class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int min = Integer.MIN_VALUE;
        for(int i = 0;i<prices.length;i++){
            profit = Math.max(profit,min+prices[i]);
            min = Math.max(min,-prices[i]);
        }
        return profit;
    }
}