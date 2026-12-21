class Solution:
    def minCostClimbingStairs(self, cost: List[int]) -> int:
        n = len(cost)
        # dp[i] = minimum cost to reach step i (before paying cost[i])
        dp = [0] * (n + 1)
        
        # You can start at step 0 or step 1 for free
        dp[0] = 0
        dp[1] = 0
        
        for i in range(2, n + 1):
            dp[i] = min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2])
            
        return dp[n]