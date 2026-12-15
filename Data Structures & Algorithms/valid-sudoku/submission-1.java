class Solution {
    public boolean isValidSudoku(char[][] board) {

        Map<String, Set<Character>> squares = new HashMap<>();
        for (int i=0; i< board.length; i++){
            Set<Character> col = new HashSet<>();
            Set<Character> row = new HashSet<>();
            for (int j=0; j< board[i].length; j++){
                if (Character.isDigit(board[i][j])){
                    if(!row.add(board[i][j])){
                        return false;
                    }
                }

                if (Character.isDigit(board[j][i])){
                    if (!col.add(board[j][i])){
                        return false;
                    }
                }
                String square = (i/3)+"_"+(j/3);
                squares.putIfAbsent(square, new HashSet<>());
                if (Character.isDigit(board[i][j])){
                    if (!squares.get(square).add(board[i][j])){
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
