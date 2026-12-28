class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int l = 0, r = 0, n = s.length();
        int maxLen = 0;
        Set<Character> set = new HashSet<>();

        while ( r < n) {
            char c = s.charAt(r);

            //IMPORTANT -- while the set contains c, increemnt l , remove the left char, window contains non-duplicates.
            while(set.contains(c)) {
                set.remove(s.charAt(l));
                l++;
            }
            

            set.add(c);
            maxLen = Integer.max(r - l + 1, maxLen);
            r++;

        }

        return maxLen;
    }
}
