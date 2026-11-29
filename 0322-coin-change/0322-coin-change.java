class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        for(int i=0;i<amount+1;i++){
            dp[i] = amount+1;
        }
        dp[0] = 0;

        for(int a=1;a<amount+1;a++){
            for(int c=0;c<coins.length;c++){
                int coin = coins[c];
                if(a-coin >= 0){
                    dp[a] = Math.min(dp[a],1+dp[a-coin]);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
}