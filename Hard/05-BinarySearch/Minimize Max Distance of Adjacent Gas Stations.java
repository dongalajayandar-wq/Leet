class Solution {
    public double minMaxDist(int[] stations, int k) {
        int n=stations.length;
        int have[]=new int[n-1];
        for(int station=0;station<k;station++){
            double maxlength=-1; int maxind=-1;
            for(int i=0;i<n-1;i++){
                int diff=stations[i+1]-stations[i];
                double length = (double)diff / (have[i] + 1);
                if(length>maxlength){
                        maxlength=length;
                        maxind=i;
                }
                
            }
            have[maxind]++;
        }
             double ans=0;
            for(int i=0;i<n-1;i++){
                 int diff=stations[i+1]-stations[i];
               double length = (double)diff / (have[i] + 1);
                ans=Math.max(ans,length);
            }
          
        
        return ans;
        
    }
}
