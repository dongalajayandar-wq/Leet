class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int trget) {
        ArrayList<List<Integer>> ns=new ArrayList<>();
        f(0,new ArrayList<>(),nums,trget,ns);
        return ns;
    }
    public void f(int index, List<Integer>list,int[] nums,int trget, ArrayList<List<Integer>> ns){
        if(index==nums.length){
            if(trget==0){
                ns.add(new ArrayList<>(list));
            }
            return ;
        }
        if(nums[index]<=trget){
            list.add(nums[index]);
            f(index,list,nums,trget-nums[index],ns);
            list.remove(list.size()-1);
        }
        f(index+1,list,nums,trget,ns);
    }
}
