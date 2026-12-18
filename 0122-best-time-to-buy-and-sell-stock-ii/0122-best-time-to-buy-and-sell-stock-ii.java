class Solution {
    public int maxProfit(int[] prices) {
        int nohold=0;
        int hold=-prices[0];
        for(int i=1;i<prices.length;i++){
            int phold=hold;
            int pnohold=nohold;
            hold=Math.max(phold,pnohold-prices[i]);
            nohold=Math.max(pnohold,phold+prices[i]);

        }
        return nohold;
    }
}