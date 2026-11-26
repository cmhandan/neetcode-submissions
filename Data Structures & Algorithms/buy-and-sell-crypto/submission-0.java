class Solution {
    public int maxProfit(int[] prices) {
        int minBuy = Integer.MAX_VALUE, earn = 0;
        for (int val : prices) {
            if (val < minBuy) {
                minBuy = val;
            }
            earn = Math.max(earn, val - minBuy);
        }
        return earn;
    }
}
