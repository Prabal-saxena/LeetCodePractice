package Arrays;

public class BuyAndSellStocks {
    public static void main(String[] arg){
        int[] nums = new int[]{1,2};

        System.out.print(maxProfit(nums));
    }

    public static int maxProfit(int[] prices) {
        int maxProfit = Integer.MIN_VALUE;
        int left = 0;
        int right = 1;

        while (left< prices.length -1 && right <= prices.length-1){

            if((prices[right] - prices[left]) < 0) {
                left++;
                right = left+1;
                continue;
            }

            if((prices[right] - prices[left])>maxProfit){
                maxProfit = prices[right] - prices[left];
            }
            right++;
        }
        return Math.max(maxProfit, 0);
    }
}
