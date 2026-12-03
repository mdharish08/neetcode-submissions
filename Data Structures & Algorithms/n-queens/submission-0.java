class Solution {
    List<List<String>> ans = new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        for(char[] c : board){
            Arrays.fill(c, '.');
        }

        fillBoard(board, 0, n);
        return ans;
    }

    private final boolean fillBoard(char[][] b, int i ,int n){
        if(i == n){
            List<String> val = new ArrayList<>();
            for(char[] c : b){
                val.add(new String(c));
            }
            ans.add(val);
            return true;
        }

        for(int j = 0 ; j < n; j++){
            if(!isValid(b, i , j,n)){
                continue;
            }
            b[i][j] = 'Q';
            fillBoard(b,i+1,n);
            b[i][j] = '.';
        }
        return false;
    }

    private final boolean isValid(char[][] b , int i , int j, int n){
        for(int r = i - 1 ; r >=0 ; r--){
            if(b[r][j] == 'Q'){
                return false;
            }
        }

        for(int r = i -1 , c = j -1 ; r >= 0 && c >=0; r--,c--){
            if(b[r][c] == 'Q'){
                return false;
            }
        }

        for(int r = i -1 , c = j + 1 ; r >= 0 && c < n; r--,c++){
            if(b[r][c] == 'Q'){
                return false;
            }
        }
        return true;
    }
}
