class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int max=0;
        
        for(int it:set){
           
            if(!set.contains(it-1)){
                int count=1;
                 int x=it;
            
            while(set.contains(x+1)){
                count++;
                x=x+1;
            }
             max=Math.max(max,count);
            }
           
        }
        return max;
    }
}