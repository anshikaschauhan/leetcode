class Solution {

    public static void subsetFunc(int[] nums, List<List<Integer>> ans, int index, List<Integer> subList){
        // adding the sublist into the ans list
        ans.add(new ArrayList<>(subList));
        for(int i = index; i < nums.length; i++) {
            // adding the current data into the sublist
            subList.add(nums[i]);
            // calling a recursive call for the complete array 
            subsetFunc(nums, ans, i + 1, subList);
            // backtracking to check the notpick posibility means removing the last data
            subList.remove(subList.size() - 1);
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        subsetFunc(nums, ans, 0, new ArrayList<>());
        return ans;
    }
}