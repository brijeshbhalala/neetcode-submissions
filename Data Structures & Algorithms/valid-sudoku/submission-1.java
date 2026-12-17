class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> set = new HashSet<>();
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board[0].length; j++) {
                char num = board[i][j];
                if(num == '.') {
                    continue;
                }
                if(set.contains(num + "in row" + i) || set.contains(num + "in column" + j) || set.contains(num + "in box" + i/3 + "-" + j/3)) {
                    return false;
                }
                set.add(num + "in row" + i);
                set.add(num + "in column" + j);
                set.add(num + "in box" + i/3 + "-" + j/3);
            }
        }
        return true;
    }
}
