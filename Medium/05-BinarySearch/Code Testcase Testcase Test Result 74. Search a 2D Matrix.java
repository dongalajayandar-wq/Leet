 // most optimal doing hypothetically
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length; int n=matrix[0].length;
        int low=0; int high=m*n-1;
        while(low<=high){
            int mid=(low+high)/2;
            int req1=mid/n;
            int req2=mid%n; int wanted=matrix[req1][req2];
            if(wanted==target){
                return true;
            }else if(wanted>=target){
                 high=mid-1;
            }else{
                low=mid+1;
               
            }
        }
        return false;
    }
}
