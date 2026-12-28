class Solution {
    public boolean checkValidString(String s) {
        
        Stack<Integer> openStack = new Stack<>();
        Stack<Integer> starStack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                openStack.push(i);
            } else if (s.charAt(i) == ')') {
                if (!openStack.isEmpty()) {
                    openStack.pop();
                    continue;
                } 

                if(!starStack.isEmpty()) {
                    starStack.pop(); //treating star as a '('
                    continue;
                }

                return false;
            } else {
                starStack.push(i);
            }
        }

        while (!openStack.isEmpty()) {
            if (starStack.isEmpty()) {
                return false;
            }

            int openIdx = openStack.pop();
            int starIdx = starStack.pop(); // treating * as a )

            if (openIdx > starIdx) { 
                return false;
            }
        }

        return openStack.isEmpty();
    }
}
