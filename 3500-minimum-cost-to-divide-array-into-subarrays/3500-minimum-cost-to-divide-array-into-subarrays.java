class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pn=new long[n+1];
        long[] pc=new long[n+1];
        for(int i=0;i<n;i++){
            pn[i+1]=pn[i]+nums[i];
            pc[i+1]=pc[i]+cost[i];
        }
        long[] dp=new long[n+1];
        Arrays.fill(dp,Long.MAX_VALUE/2);
        dp[n]=0;
        for(int l=n-1;l>=0;l--){
            long suff=pc[n]-pc[l];
            for(int r=l;r<n;r++){
                long sub=pc[r+1]-pc[l];
                long curr=(pn[r+1]*sub)+(k*suff);
                dp[l]=Math.min(dp[l],curr+dp[r+1]);
            }
        }
        return dp[0];
    }
}