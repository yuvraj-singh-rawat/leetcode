class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<String>();
        solve("", 0, 0, n, res);
        return res;
    }

    public void solve(String str, int open, int close, int n, List<String> ans) {
        if (open == n && close == n) {
            ans.add(str);
            return;
        }

        if (open < n) {
            solve(str + "(" , open + 1, close, n, ans);
        }

        if (close < open) {
            solve(str + ")", open, close + 1, n, ans);
        }
    }
}