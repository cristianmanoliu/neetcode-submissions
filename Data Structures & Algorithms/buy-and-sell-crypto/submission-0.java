class Solution {
    public int maxProfit(int[] prices) {
         int leftSlider = 0;
    int rightSlider = 1;
    int maxProfit = 0;
    while (leftSlider < prices.length && rightSlider < prices.length) {
      if (prices[leftSlider] < prices[rightSlider]) {
        maxProfit = Math.max(maxProfit, prices[rightSlider] - prices[leftSlider]);
      } else {
        leftSlider = rightSlider;
      }
      rightSlider++;
    }
    return maxProfit;
    }
}
