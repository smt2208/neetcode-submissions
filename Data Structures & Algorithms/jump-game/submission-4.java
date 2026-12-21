class Solution {
    // Use Boolean wrapper class so default values are null (unvisited)
    Boolean[] t = new Boolean[10001];

    public boolean canJump(int[] nums) {
        int n = nums.length;
        return helper(nums, n, 0);
    }

    public boolean helper(int[] nums, int n, int idx) {
        // Use >= in case a jump overshoots the last index
        if (idx >= n - 1) return true;
        
        // Check if this index has already been computed
        if (t[idx] != null) return t[idx];

        // Use <= because you can jump up to nums[idx] steps
        for (int i = 1; i <= nums[idx]; i++) {
            if (helper(nums, n, idx + i)) {
                return t[idx] = true;
            }
        }
        
        return t[idx] = false;
    }
}
