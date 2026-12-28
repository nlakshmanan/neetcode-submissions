class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        List<HashSet<Integer>> cols = new ArrayList<>();
        List<HashSet<Integer>> rows = new ArrayList<>();
        List<HashSet<Integer>> squares = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            cols.add(new HashSet<Integer>());
            rows.add(new HashSet<Integer>());
            squares.add(new HashSet<Integer>());
        }

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                char numChar = board[row][col];
                if (numChar == '.') {
                    continue;
                }
                int num = Character.getNumericValue(numChar);
                // row = 3 col = 3 , sqId = 4
                // 3 / 3 = 1 ; 3 = 1; 4
                // row = 7 col = 3, sqId 
                // 7/3 = 2 ; col = 3, sqid = 5
                //Important
                //.  0.  1.   2
                // 0. 0.  1.  2
                // 1  3.  4.  5
                // 2. 6.  7.  8
                int sqId = ((row/3) * 3)  + (col/3);

                if (cols.get(col).contains(num) || 
                rows.get(row).contains(num) || 
                squares.get(sqId).contains(num)) {
                    return false;
                } 

                cols.get(col).add(num);
                rows.get(row).add(num);
                squares.get(sqId).add(num);
                
            }
        }
        return true;
    }
}
