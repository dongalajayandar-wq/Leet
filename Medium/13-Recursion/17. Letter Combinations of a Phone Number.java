class Solution {
    public List<String> letterCombinations(String digits) {
        ArrayList<String> ns = new ArrayList<>();
        fun(0, digits, new StringBuilder(), ns);
        return ns;
    }

    public void fun(int index, String digits, StringBuilder sb, ArrayList<String> ns) {
        if (index == digits.length()) {
            ns.add(sb.toString());
            return;
        }
        String [] mp={" "," ","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        int d=digits.charAt(index)-'0';
        String letter=mp[d];
        for(int i=0;i<letter.length();i++){
            sb.append(letter.charAt(i));
            fun(index+1,digits,sb,ns);
             sb.deleteCharAt(sb.length()-1);
        }

    }
}
