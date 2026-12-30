class Solution {
    public ArrayList<Integer> subsetSums(int[] nums) {
        ArrayList<Integer> ns=new ArrayList<>();
        f(0,0,nums,ns);
        Collections.sort(ns);
        return ns;
    }
    public void f(int index,int sum,int []nums, ArrayList<Integer> ns){
        if(index==nums.length){
            ns.add(sum);
            return;
        }
        
        sum+=nums[index];
        f(index+1,sum,nums,ns);
        // remove
        sum-=nums[index];
        f(index+1,sum,nums,ns);
    }
}
