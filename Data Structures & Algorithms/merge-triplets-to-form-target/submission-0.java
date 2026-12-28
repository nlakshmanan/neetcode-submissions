class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        
        //If a triplet has a number greater than target at a position, ignore it
        //From the remaining set of triplets, see if there is a number in that position
        
        int n = triplets.length;
        Boolean[] ignore = new Boolean[n];
        Boolean[] foundPossible = new Boolean[]{false,false,false};
        for (int i = 0; i < n; i++) {
            if (target[0] < triplets[i][0] || target[1] < triplets[i][1] || target[2] < triplets[i][2]) {
                ignore[i] = true;
            } else {
                if (target[0] == triplets[i][0]) {
                    foundPossible[0] = true;
                }
                if (target[1] == triplets[i][1]) {
                    foundPossible[1] = true;
                }
                if (target[2] == triplets[i][2]) {
                    foundPossible[2] = true;
                }
            }
        }

        return foundPossible[0] && foundPossible[1] && foundPossible[2];
    }
}
