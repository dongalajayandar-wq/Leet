class Solution {
    public long wonderfulSubstrings(String word) {
        int count=0;
        for(int i=0;i<word.length();i++){
            int freq[]=new int[26];
            int odd=0;
            for(int j=i;j<word.length();j++){
                int idx=word.charAt(j)-'a';
                freq[idx]++;
                if(freq[idx]%2==1){
                    odd++;
                }else{
                    odd--;
                }
                if(odd<=1){
                    count++;
                }
            }
        }
        return count;
    }
}
