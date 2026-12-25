class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        ArrayList<List<Integer>> ans=new ArrayList<>();
        f(0,new ArrayList<>(),nums,ans);
        return ans;
    }
    public void f(int index,ArrayList<Integer>list,int[]nums, List<List<Integer>> ans){
        if(index==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        // take
        list.add(nums[index]);
        f(index+1,list,nums,ans);
        // remove
        list.remove(list.size()-1); 
        // not take
        f(index+1,list,nums,ans);
       
    }
}
