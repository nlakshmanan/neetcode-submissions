class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        return interleaveHelper(s1, s2, s3, s1.length(), s2.length(), s3.length(), 0, 0, new HashMap<>());
    }

    public boolean interleaveHelper(String s1, String s2, String s3, int s1Len, int s2Len, int s3Len, int i, int j, HashMap<String,Boolean> dp) {
        if (i == s1Len && j == s2Len && (i+j) == s3Len) {
            return true;
        }

        String key = i + "-" + j;
        if (dp.containsKey(key)) {
            return dp.get(key);
        }
        
        boolean retValue = false;
        if (i < s1Len && j < s2Len && i+j < s3Len && s3.charAt(i+j) == s1.charAt(i) && s3.charAt(i+j) == s2.charAt(j)) {
            boolean res1 = interleaveHelper(s1, s2, s3, s1Len, s2Len, s3Len, i+1, j, dp);
            if (res1) {
                dp.put(key,true);
                return true;
            }
            retValue = interleaveHelper(s1, s2, s3, s1Len, s2Len, s3Len, i, j+1, dp);
        } else if (i < s1Len && i+j < s3Len && s3.charAt(i+j) == s1.charAt(i)) {
            retValue =  interleaveHelper(s1, s2, s3, s1Len, s2Len, s3Len, i+1, j, dp);
        } else if(j < s2Len && i+j < s3Len && s3.charAt(i+j) == s2.charAt(j)) {
            retValue =  interleaveHelper(s1, s2, s3, s1Len, s2Len, s3Len, i, j+1, dp);
        }
        
        dp.put(key,retValue);
        return retValue;
    }
}
