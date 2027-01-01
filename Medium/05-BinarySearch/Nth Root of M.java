class Solution {
  public int fun(int n, int mi, int m) {
    int ns = 1;
    for (int i = 1; i <= n; i++) {
      ns = ns * mi;
      if (ns>m) {
        return ns;
      }
    }
    return ns;
  }
  public int nthRoot(int n, int m) {
      if(m==0) return 0;
    int low = 1;
    int high = m;
    while (low <= high) {
      int mid = (low + high) / 2;
      int vl = fun(n, mid, m);
      if (vl == m){
        return mid;
      } else if (vl > m) {
        high = mid - 1;
      } else  {

        low = mid + 1;
      }
    }
    return -1;
  }
}
