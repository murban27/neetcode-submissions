class Solution {
    public int maxProfit(int[] prices) {
                int startIndex=1;
        int endIndex=prices.length-1;
        int currentMax=0;
        int currentmin=prices[0];
        while(startIndex<=endIndex)
        {
            if(prices[startIndex]<currentmin)
            {
                currentmin=prices[startIndex];
            }
            currentMax=Math.max(currentMax,prices[startIndex]-currentmin);

            startIndex++;
        }
        return currentMax;
    }
}
