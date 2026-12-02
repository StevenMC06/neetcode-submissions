class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);

        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();

        dfs(nums, 0, curr, res);
        return res;
    }

    private void dfs(int[] nums, int index, List<Integer> curr, List<List<Integer>> res) {
        if(index == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }

        // take
        curr.add(nums[index]);
        dfs(nums,index+1, curr, res);
        // undo

        curr.remove(curr.size()-1);
        // move on if its the same start
        while(index < nums.length-1 && nums[index] == nums[index+1]) {
            index++;
        }

        dfs(nums, index+1, curr, res);
        // skip
    }
}
