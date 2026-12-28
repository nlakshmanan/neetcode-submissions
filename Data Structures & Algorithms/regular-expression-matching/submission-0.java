class Solution {
    public boolean isMatch(String s, String p) {
        /*
        Decision Tree: Use the * or don't use the *.
        */

        int m = s.length();
        int n = p.length();

        return isMatchHelper(s, p, 0, 0, m, n, new HashMap<>());

    }

    //dfs (i,j)
    public boolean isMatchHelper(String s, String p, int i, int j, int m, int n, HashMap<String, Boolean> dp) {
    
        if (i == m && j == n) {
            return true;
        } 

        /*The Problem: If the pattern p still has characters left (like a*) 
        but the string s is empty (i == m), your code will crash trying to access s.charAt(i). 
        if (i > m || j >n) {
            return false;
        }*/
        /*
        The Problem: This is now too restrictive.

            If s = "" and p = "a*", the correct answer is true.

            With your new check, if i == m (empty string), you immediately return false.

            The Fix: You should only return false immediately if the pattern is exhausted (j >= n) but the string is not. If the string is exhausted but the pattern remains, you need to keep evaluating because the pattern might be something like a*b*, which matches an empty string.
                    
        if (i >= m || j >=n) {
            return false;
        }*/
        if (j >=n) { //return only if the pattern is exhausted
            return false;
        }
        boolean isMatch = false;
        String key = i + "-" + j;

        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        /*
        Question: what if .*, a* and a

        Answer: The * Precedence (The "Look-Ahead" Problem)
In Regex, the * applies to the character before it. Your code checks for the * after it has already tried to match a single character.
        */
        /*if (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.') {
            isMatch = isMatchHelper(s,p,i+1, j+1, m, n , dp);
        }*/

        

        
            if (j+1 < n && p.charAt(j+1) == '*') {

                /*
                1. The "Skip" Choice is Mandatory
                    In your * logic, you have an if-else:

                    Java
                    if (s.charAt(i) == p.charAt(j)) { // use *
                        isMatch = isMatchHelper(s, p, i+1, j, m, n, dp);
                    } else { // don't use the *
                        isMatch = isMatchHelper(s, p, i, j+2, m, n, dp);
                    }
                    The Problem: Even if s.charAt(i) == p.charAt(j), you must have the option to skip the * (treat it as zero occurrences).

                    Example: s = "a", p = "a*a".

                    If your code matches the first a with a*, it consumes the a in the string. Then it looks for another a in the pattern but the string is empty.

                    The Fix: When a * is present, you should check the result of "Skipping the *" OR "Using the *" (if the characters match).
                    */
                /*if (s.charAt(i) == p.charAt(j)) { //use *
                    isMatch = isMatchHelper(s,p,i+1, j, m, n , dp);
                } else { //don't use the *
                    isMatch = isMatchHelper(s,p,i, j+2, m, n , dp);
                }*/

                /*
                1. The "Use the Star" Condition
                In your code:

                Java
                isMatch = isMatchHelper(s, p, i+1, j, m, n, dp) || isMatchHelper(s, p, i, j+2, m, n, dp);
                The Problem: You are trying to "Use the star" (i+1, j) regardless of whether the current characters actually match.

                The Rule: You can only move forward in the string s (consume a character) if the current character s.charAt(i) actually matches the pattern character p.charAt(j) (or if the pattern is .).

                The Risk: If s = "b" and p = "a*", your code will try to match the b with a*, move to i+1, and potentially return a false positive or crash.

                2. Guarding the "Use" Branch
                Just like in the standard path, the "Use the Star" branch needs to check if i < m.

                The Scenario: If s = "" and p = "a*".

                The Flow: Your code will correctly try to "Skip the star" (i, j+2), which leads to a match. But, it will also try to "Use the star" (i+1, j). When that recursive call starts, the very first thing it will do is look at the else block or try to evaluate matches, and if i is already at m, you cannot increment it further or check its character.
                */
                boolean skipStar = isMatchHelper(s,p,i, j+2, m, n , dp);
                boolean useStar = false;
                /*
                The Missing "Dot" in the Star Path
                Look at your current check for using the star:

                Java
                if ((i < m) && (s.charAt(i) == p.charAt(j))) {
                    useStar = isMatchHelper(s,p,i+1, j, m, n , dp);
                }
                The Problem: You are checking if the characters match exactly, but you forgot that p.charAt(j) could be a . (dot).

                The Rule: A .* should be able to match any character and continue matching.

                The Fix: You need to apply the same matching logic here that you used in your else block: a match is valid if the characters are equal OR if the pattern character is a ..
                                */
                if ((i < m) && ((s.charAt(i) == p.charAt(j) || ('.'== p.charAt(j) )))) {
                    useStar = isMatchHelper(s,p,i+1, j, m, n , dp);
                }
                isMatch =  skipStar || useStar;
                
                

            } else {
        
        /*
                3. The isMatch != true Logic Flow
        Look closely at how your code flows when a * is detected:

        Java
        if (j+1 < n && p.charAt(j+1) == '*') {
            // Branch A: Use or Skip the star
            isMatch = isMatchHelper(...) || isMatchHelper(...);
        }

        if (isMatch != true) {
            // Branch B: Standard single character match
            if (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.') {
                isMatch = isMatchHelper(s,p,i+1, j+1, m, n , dp);
            }
        }
        */
        //if (isMatch != true) {

            /*
            1. The i < m Safety Check (The "Empty String" Trap)
                You removed the if (i >= m) check (which was good!), but now your code calls s.charAt(i) inside the * logic and the standard match logic without checking if i is still within bounds.

                The Scenario: If s = "" and p = "a*".

                The Crash: Your code sees j+1 is *, so it tries to evaluate the "Use the *" branch. But since i = 0 and s.length() = 0, s.charAt(i) crashes.

                The Solution: Before you check s.charAt(i) == p.charAt(j), you must verify that i < m. If i == m, a match is only possible if you are "skipping" the *.
            */
            if ((i < m) && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.')) {
                isMatch = isMatchHelper(s,p,i+1, j+1, m, n , dp);
            }
            }
        //}

        dp.put(key, isMatch);
        return isMatch;
        
    }
}
