class Solution {
    public int numDistinct(String s, String t) {

        if (s.isEmpty() && !t.isEmpty()) {
            return 0;
        } else if (!s.isEmpty() && t.isEmpty()) {
            return 1;
        } 

        return numDistinctHelper(s, t, 0, 0, s.length(), t.length(), new HashMap<>());
        
    }

    int numDistinctHelper(String s, String t, int i, int j, int m, int n, HashMap<String,Integer> dp) {
        if (i <= m && j == n) {
            return 1;
        } 

        if (i >= m || j >= n) {
            return 0;
        }

        String key = i + "-" + j;
        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        int ans = 0;
        if (s.charAt(i) == t.charAt(j)) {
            ans = numDistinctHelper(s,t,i+1,j+1,m,n,dp);
            ans += numDistinctHelper(s,t,i+1,j,m,n,dp);
        } else {
            ans = numDistinctHelper(s,t,i+1,j,m,n,dp);
        }
        

        dp.put(key, ans);
        return ans;

    }
}
