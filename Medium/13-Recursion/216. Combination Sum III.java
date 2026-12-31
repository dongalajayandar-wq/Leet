class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        ArrayList<List<Integer>> ns = new ArrayList<>();
        f(1, 0, new ArrayList<>(), k, ns, n);
        return ns;
    }

    public void f(int index, int sum, ArrayList<Integer> list, int k, ArrayList<List<Integer>> ns, int n) {
        if (list.size() == k) {
            if (sum == n) {
                ns.add(new ArrayList<>(list));
            }
            return;
        }
        if (index > 9) {
            return;
        }
        list.add(index);
        sum += index;
        f(index + 1, sum, list, k, ns, n);
        list.remove(list.size() - 1);
        sum -= index;
        f(index + 1, sum, list, k, ns, n);
    }
}
