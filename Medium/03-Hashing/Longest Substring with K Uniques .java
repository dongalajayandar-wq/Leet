class Solution {
    public int longestKSubstr(String s, int k) {
    int max=-1;
    int distinct=0;
        int left=0;
        int freq[]=new int[256];
        for(int right=0;right<s.length();right++){
            int ch=s.charAt(right);
           
            if(freq[ch-'a']==0) distinct++;
            freq[ch-'a']++;
            while(distinct>k){
                freq[s.charAt(left)-'a']--;
                if(freq[s.charAt(left)-'a']==0)distinct--;
                left++;
            }
            if(distinct==k){
                int len=right-left+1;
                max=Math.max(max,len);
            }
        }
        return max;
    }
}
