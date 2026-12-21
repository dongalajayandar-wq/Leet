class Solution {
    public int fun(int []nums,int goal){
        if(goal<0){
            return 0;
        }
          int count=0;
        int left=0; int right=0;
        int sum=0;
        while(right<nums.length){
            if((nums[right])%2==0) nums[right]=0;
            else nums[right]=1;
            sum+=nums[right];
            while(sum>goal){
                sum-=nums[left];
                left++;
            }
            count+=right-left+1;
            right++;
        }
        return count;
    }
    public int numberOfSubarrays(int[] nums, int goal) {
        return fun(nums,goal)-fun(nums,goal-1);
    }
}
