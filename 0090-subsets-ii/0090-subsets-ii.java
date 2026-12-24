class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        solve(nums, 0);
        return ans;
    }

    public void solve(int[] nums, int index) {

        if (index == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[index]);
        solve(nums, index + 1);
        temp.remove(temp.size() - 1);

       
        while (index + 1 < nums.length &&
               nums[index] == nums[index + 1]) {
            index++;
        }

        solve(nums, index + 1);
    }
}