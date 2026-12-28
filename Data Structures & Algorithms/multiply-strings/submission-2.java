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
         1
        123
          4
        ===
        492
        */
        for (int i=n-1; i >= 0; i--) { // i = 4
            int multiplier = num2.charAt(i) - '0';
            idx = n - i - 1;
            for (int j = m-1; j >= 0; j--) { // j = 3
                int multiplend = num1.charAt(j) - '0';
                int product = (multiplend * multiplier) + ans[idx];
                ans[idx] = product % 10;
                ans[idx+1] += product / 10;
                idx++;
            }
        }

        StringBuilder ansSb = new StringBuilder();
        boolean trailingZero = true;
        for (int i = m + n - 1; i >= 0; i--) {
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
