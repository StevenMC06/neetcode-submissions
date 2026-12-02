class Solution {
    public List<List<Integer>> permute(int[] nums) {
        boolean[] used = new boolean[nums.length];
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        dfs(nums,used, curr, res);
        return res;
    }

    private void dfs(int[] nums,boolean[] used , List<Integer> curr, List<List<Integer>> res){
        if(curr.size() == nums.length ){
            res.add(new ArrayList<>(curr));
            return;
        }

        for(int i = 0; i < nums.length; i++) {
            if(used[i]) {
                continue; 
            }

            used[i] = true;
            curr.add(nums[i]); 

            // chose next 
            dfs(nums,used, curr, res);

            // undo
            curr.remove(curr.size()-1);
            used[i] = false;



        }
    }
}
