class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        HashMap<Integer,Set<Character>> row = new HashMap<>();
        HashMap<Integer,Set<Character>> col = new HashMap<>();

        HashMap<Integer,Set<Character>> grid = new HashMap<>();
        // a cell (i,j) has grid number i/3 + j/3

        for (int i=0; i<9; i++) {
            for (int j=0; j<9; j++) {
                row.putIfAbsent(i,new HashSet<>());
                col.putIfAbsent(j,new HashSet<>());
                int gridNum = ((i/3) * 3) + j/3;
                grid.putIfAbsent(gridNum,new HashSet<>());

                if (board[i][j] == '.') {
                    continue;
                }

                if (row.get(i).contains(board[i][j]) || 
                    col.get(j).contains(board[i][j]) ||
                    grid.get(gridNum).contains(board[i][j])) {
                        System.out.println (" i " + i + " j " + j + " grid " + gridNum + " " + board[i][j]);
                        return false;
                    }
                
                row.get(i).add(board[i][j]);
                col.get(j).add(board[i][j]);
                grid.get(gridNum).add(board[i][j]);
                

            }
        }
        return true;
    }
}
