
class Solution {
    HashSet<List<Integer>> ans;

    void solve(int[] a, int idx, int target, int sum, int n, List<Integer> l, int count) {
        if (idx == n) {
            if (sum == target) {
                ans.add(new ArrayList<>(l));
            }
            return;
        }

        if (sum > target) {
            return;
        }

        if (sum + a[idx] <= target) {
            l.add(a[idx]);
            solve(a, idx + 1, target, sum + a[idx], n, l, count);
            l.remove(l.size() - 1);
        }

        int next = idx + 1;
        while (next < n && a[next] == a[idx]) {
            next++;
        }

        solve(a, next, target, sum, n, l, count + 1);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        ans = new HashSet<>();
        Arrays.sort(candidates);

        List<Integer> l = new ArrayList<>();
        solve(candidates, 0, target, 0, candidates.length, l, 0);

        List<List<Integer>> r = new ArrayList<>();
        for (List<Integer> i : ans) {
            r.add(i);
        }

        return r;
    }
}
