class Solution {
    public int maxProfit(int[] prices) {
     int min_price = Integer.MAX_VALUE;
     int max_profit=0;
     
     for(int i=0;i<prices.length;i++){
        if(min_price > prices[i]){
            min_price = prices[i];
        }
        int current_profit = prices[i] - min_price;
        
        max_profit = Math.max(max_profit, current_profit);
     }

     return max_profit;
    }
}
