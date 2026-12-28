class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n=nums.length;
        int low=0; int high=n-2;
        while(low<=high){
            int mid=(low+high)/2;
            if(mid%2==1){
                mid -=1;
            }
            if(nums[mid]==nums[mid+1]){
               low=mid+2;
            }else{
                high=mid-1;
            }
        }
        return nums[low];
    }
}
