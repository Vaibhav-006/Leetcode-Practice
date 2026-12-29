class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount==0) return 0;
        int n= coins.length;
        int[][] dp= new int[n][amount+1];
        for(int[] arr : dp) Arrays.fill(arr, -1);
        int ans= helper(coins, dp, amount, n-1);
        if(ans==Integer.MAX_VALUE) return -1;
        return ans;
    }

    public int helper(int[] coins, int[][] dp, int amount, int idx){
        if(amount==0) return 0;
        if(idx==0){
            if(amount%coins[0]==0) return amount/coins[0];
            return Integer.MAX_VALUE;
        }
        if(dp[idx][amount]!=-1) return dp[idx][amount];
        int pick= Integer.MAX_VALUE;
        int nPick= helper(coins, dp, amount, idx-1);
        if(coins[idx]<=amount) pick= helper(coins, dp, amount-coins[idx], idx);
        if(pick!=Integer.MAX_VALUE) pick+=1;
        return dp[idx][amount]= Math.min(pick, nPick);
    }
}