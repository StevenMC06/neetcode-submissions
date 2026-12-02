class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        dfs(candidates, 0, target, curr, res);

        return res;
    }

    private void dfs(int[] can, int index, int remain, List<Integer> curr, List<List<Integer>> res) {
        if(remain == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        if(remain < 0 || index == can.length) {
            return;
        }

        // check if the starts are the same
        curr.add(can[index]);
        dfs(can, index+1, remain-can[index], curr, res);

        // undo
        curr.remove(curr.size()-1);

        // skip this value and its remainig dup

        while(index + 1 < can.length && can[index] == can[index +1]) {
            index++;
        }

        dfs(can, index+1, remain, curr, res);
        // take

        // undo

        // skip
    }
}
