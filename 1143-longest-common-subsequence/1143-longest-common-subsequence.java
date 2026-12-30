class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n1= text1.length();
        int n2= text2.length();
        int[][] dp= new int[n1][n2];
        for(int[] arr : dp){
            Arrays.fill(arr, -1);
        }
        return helper(text1, text2, dp, n1-1, n2-1);
    }

    public int helper(String text1, String text2, int[][] dp, int idx1, int idx2){
        if(idx1<0 || idx2<0) return 0;
        if(dp[idx1][idx2]!=-1) return dp[idx1][idx2];
        int same=0;
        int nSame=0;
        if(text1.charAt(idx1)==text2.charAt(idx2)){
            same= 1+helper(text1, text2, dp, idx1-1, idx2-1);
        }
        else{
            nSame=  Math.max(helper(text1, text2, dp, idx1-1, idx2), helper(text1, text2, dp, idx1, idx2-1));
        }
        return dp[idx1][idx2]= Math.max(same, nSame);
    }
}