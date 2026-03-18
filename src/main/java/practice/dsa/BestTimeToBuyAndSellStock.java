package practice.dsa;

public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        maxProfit(new int[]{2,1,2,1,0,1,2});
    }

    public static int maxProfit(int[] prices) {
        int l=0,r=l+1;
        int profit =0;
        while(l<=prices.length-1 && r<=prices.length-1){
            if(prices[l]<prices[r]){
                profit = Math.max(profit, (prices[r] - prices[l]));
            } else {
                l=r;
            }
            r++;
        }
        return profit;

    }
}
