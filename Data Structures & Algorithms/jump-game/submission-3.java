class Solution {
    public boolean canJump(int[] nums) {
        int goal = nums.length - 1; // Start at the last index

        // Iterate backwards from the second-to-last index
        for (int i = nums.length - 2; i >= 0; i--) {
            // If we can jump from current index 'i' to our 'goal'
            if (i + nums[i] >= goal) {
                // Now our new goal is to reach index 'i'
                goal = i;
            }
        }

        // If we successfully made the goal 0, we can reach the end
        return goal == 0;
    }
}