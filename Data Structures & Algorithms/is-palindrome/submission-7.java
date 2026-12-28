class Solution {
    public boolean isPalindrome(String s) {
        
        int l = 0, r = s.length()-1, n = s.length();
        while ( l < r ) {
            while( l <n && !Character.isLetterOrDigit(s.charAt(l))) {
                l++;
            }
            while( r>=0 && !Character.isLetterOrDigit(s.charAt(r))) {
                r--;
            }
            if ( l >= n || r < 0){
                break;
            }
            if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))
            ) {
                return false;
            }
            l++;
            r--;
        } 

        return true;
    }
}
