class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> current=new ArrayList<>();
        backtrack(0 ,nums, current,result);
        return result;

    }
    private void backtrack(int index, int[] nums, List<Integer> current, List<List<Integer>> result){
        // Base case: we've made a pick/skip choice for every number
        if (index == nums.length) {
            // Save a COPY of current, because current keeps changing
            result.add(new ArrayList<>(current));
            return;
        }

        // Choice 1: Pick nums[index]
        current.add(nums[index]);
        backtrack(index + 1, nums, current, result);

        // Backtrack: Undo the pick so we can try skipping
        current.remove(current.size() - 1);

        // Choice 2: Skip nums[index]
        backtrack(index + 1, nums, current, result);
    }
    
}
