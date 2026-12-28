class Solution {
    public int minDistance(String word1, String word2) {
        
        return getMinDistance(word1, word2, word1.length(), word2.length(), 0, 0, new HashMap<>());
    }

    public int getMinDistance(String word1, String word2, int m, int n, int i, int j, HashMap<String,Integer> dp) {

        if (i == m) {
            return n - j;
        }

        if (j == n) {
            return m - i;
        }


        String key = i + "-" + j;
        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        int minOps = 0;
        if ( word1.charAt(i) == word2.charAt(j)) {
            minOps = getMinDistance(word1,word2,m,n,i+1,j+1,dp);
        } else {
            //insert
            minOps = 1 + getMinDistance(word1,word2,m,n,i,j+1,dp);
            //delete
            minOps = Integer.min(minOps, 1 + getMinDistance(word1,word2,m,n,i+1,j,dp));
            //replace
            minOps = Integer.min(minOps, 1 + getMinDistance(word1,word2,m,n,i+1,j+1,dp));
        }
        dp.put(key,minOps);
        return minOps;
    }
}
