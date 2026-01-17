package leetcode.Stocks;

public class BuyAndSellStock1 {
    static void main() {
        int[] prices = {7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }

    public static int maxProfit(int[] prices) {

        int min = prices[0], profit =0;
        for(int i = 1;i <prices.length;i++){

            int max = prices[i] - min;
            profit = Math.max(max, profit);
            min = Math.min(min, prices[i]);
        }
        return profit;
    }
}
