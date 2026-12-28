class Solution {
    public String multiply(String num1, String num2) {
        
        /*
        Intution:
        To handle strings of any length, you should use an integer array to store the individual digits of the result. 
        The maximum length of the product of two numbers with lengths $m$ and $n$ is $m + n$
        */
        int m = num1.length();
        int n = num2.length();
        int [] ans = new int[m + n]; //storing ans in reverse way
        int idx = 0;
        /*
        012
         1
        123 <- index i , say i = 2
        4 <- index j , say j = 0
        ===
        492 <- ans index borrow ar (i+j) , borrow at (i+j-1)
        */
        for (int i=n-1; i >= 0; i--) { // i = 4
            int multiplier = num2.charAt(i) - '0';
            for (int j = m-1; j >= 0; j--) { // j = 3
                int multiplend = num1.charAt(j) - '0';
                int product = (multiplend * multiplier) + ans[i+j+1];
                ans[i + j + 1] = product % 10;
                ans[i + j] += product / 10;
                idx++;
            }
        }

        StringBuilder ansSb = new StringBuilder();
        boolean trailingZero = true;
        for (int i = 0; i < m+n; i++) {
            if (ans[i] == 0 && trailingZero) {
                continue;
            }
            trailingZero = false;
            ansSb.append(ans[i]);
        }
        if (ansSb.isEmpty()) {
            ansSb.append("0");
        }
        return ansSb.toString();
    }
}
