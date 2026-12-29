class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int trget) {
        Arrays.sort(nums);
        ArrayList<List<Integer>> ns = new ArrayList<>();
        f(0, trget, new ArrayList<>(), nums, ns);
        return ns;
    }

    public void f(int index, int trget, ArrayList<Integer> list, int[] nums,
            ArrayList<List<Integer>> ns) {
        if (trget == 0) {
            ns.add(new ArrayList<>(list));
        }
        for (int i = index; i < nums.length; i++) {
            if (i > index && nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] > trget) {
                break;
            }
        
            list.add(nums[i]);
        f(i+1,trget-nums[i],list,nums,ns);
            list.remove(list.size()-1);
    }
}
}
