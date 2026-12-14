class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        // Approach
        // Mark '#' which cannot be captured
        // Mark all the 'O' to 'X'
        // Mark '#' back to 'O'

        // Mark '#' which cannot be captured
        for (int i = 0; i < m; i++) {
            dfs(board, i, 0, m, n); // DFS from the left most edge
            dfs(board, i, n - 1, m, n); // DFS from the right most edge
        }

        for (int i = 0; i < n; i++) {
            dfs(board, 0, i, m, n); // DFS from the top edge
            dfs(board, m - 1, i, m, n); // DFS from the bottom edge
        }

        // Update 'O' to 'X'. i.e. capturing phas
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }

        // Update '#' to 'O'. i.e. capturing phas
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }

        // print(board);
    }

    private void dfs(char[][] board, int row, int col, int m, int n) {
        if (board[row][col] != 'O') {
            return;
        }

        board[row][col] = '#';

        int[][] DIRS = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] dir : DIRS) {
            int x = row + dir[0];
            int y = col + dir[1];

            if (isValid(x, y, m, n)) {
                dfs(board, x, y, m, n);
            }
        }
    }

    private boolean isValid(int x, int y, int m, int n) {
        return x >= 0 && y >= 0 && x < m && y < n;
    }

    private void print(char[][] visited) {
        for (int i = 0; i < visited.length; i++) {
            for (int j = 0; j < visited[0].length; j++) {
                System.out.print(visited[i][j] + " ");
            }
            System.out.println();
        }
    }
}