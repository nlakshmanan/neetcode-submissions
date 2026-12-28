class Solution {
    public double myPow(double x, int n) {
        
        /*
        calculate x to power of n
        res = x * x
        n = n/2;
        if (n is odd) -> add to the result 

        x = 5
        n = 1
        result = 25 * 625 * 625 -> 5^(2) * 5 ^ (4) * 5 ^ (4)
        temp = 625 * 625
        */

        double result = 1;
        double temp = x;

        if ( n < 0) {
            temp = 1 / x;
            n = -1 * n;
        }

        while (n > 0) {
            if (n % 2 == 1) {
                result = result * temp;
                n = n - 1;
                continue;
            } 

            temp = temp * temp;
            n = n/2;

        }
        return result;
    }
}
