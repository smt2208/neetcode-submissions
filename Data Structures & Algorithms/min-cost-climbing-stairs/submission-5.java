
class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] memo = new int[n + 1];
        // Fill with -1 to mark steps as "not solved yet"
        Arrays.fill(memo, -1);

        return solve(n, cost, memo);
    }

    private int solve(int i, int[] cost, int[] memo) {
        // Base case: starting at step 0 or step 1 is free
        if (i <= 1) {
            return 0;
        }

        // If we already solved step i, reuse the saved answer
        if (memo[i] != -1) {
            return memo[i];
        }

        int oneStep = solve(i - 1, cost, memo) + cost[i - 1];
        int twoSteps = solve(i - 2, cost, memo) + cost[i - 2];

        // Save the answer before returning
        memo[i] = Math.min(oneStep, twoSteps);
        return memo[i];
    }
}
