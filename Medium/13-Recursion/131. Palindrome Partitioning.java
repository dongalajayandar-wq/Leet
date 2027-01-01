class Solution {
    public List<List<String>> partition(String s) {
        ArrayList<List<String>> ns = new ArrayList<>();
        f(0, new ArrayList<String>(), s, ns);
        return ns;
    }

    public void f(int index,ArrayList<String>list,String s,ArrayList<List<String>>ns){
        if(index==s.length()){
            ns.add(new ArrayList<>(list));
            return;
        }
       
        for(int i=index;i<s.length();i++){
         String sub=s.substring(index,i+1);
            if(isPlindrome(sub)){
                list.add(sub);
                f(i+1,list,s,ns);
                list.remove(list.size()-1);
              
            }
        }
    }

    public boolean isPlindrome(String s) {
        int low=0; int high=s.length()-1;
        while(low<=high){
            if(s.charAt(low)!=s.charAt(high)){
                return false;
            }
            low++; high--;
        }
        return true;
    }
}


