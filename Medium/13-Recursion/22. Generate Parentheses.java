class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ns = new ArrayList<>();
        f(0, 0,n, new StringBuilder(), ns);
        return ns;
    }

    public void f(int open, int lose ,int n, StringBuilder sb, List<String> ns) {
        if (open == n&&lose==n) {
            ns.add(sb.toString());
            return;
        }
        if(open<n){
        sb.append('(');
        f(open+1,lose,n,sb,ns);
        sb.deleteCharAt(sb.length()-1);
        }
        if(lose<open){
        sb.append(')');
        f(open,lose+1,n,sb,ns);
        sb.deleteCharAt(sb.length()-1);
        }
    }
}
