class Solution:
    def minCostClimbingStairs(self, cost: List[int]) -> int:
        n = len(cost)
        if n <= 1:
            return 0
            
        prev2 = cost[0]  # total cost to reach & pay for step 0
        prev1 = cost[1]  # total cost to reach & pay for step 1
        
        for i in range(2, n):
            # Pay cost[i] after coming from either step i-1 or step i-2
            current = cost[i] + min(prev1, prev2)
            prev2 = prev1
            prev1 = current
            
        # You can reach the top from either of the last two steps
        return min(prev1, prev2)
