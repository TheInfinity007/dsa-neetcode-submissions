class Solution {
    int[][] DIRS = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // Approach: Multi BFS,
        // Enqueue all the indexes having the rotten tomatoes
        // BFS on rotten tomatoes and expand in all directions marking on BFS as 1 unit of time

        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    queue.add(new int[] {i, j});
                }
            }
        }

        int res = traverseBFS(grid, queue, m, n);

        // Check if there are any fresh tomatoes left.
        // This can happen if a fresh tomoto is surrounded by empty cell;

        boolean foundFreshTomato = false;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    foundFreshTomato = true;
                    break;
                }
            }
            if (foundFreshTomato) {
                break;
            }
        }

        if (foundFreshTomato) {
            return -1;
        }

        return res;
    }

    private int traverseBFS(int[][] grid, Queue<int[]> queue, int m, int n) {
        int time = 0;

        while (queue.size() > 0) {
            int size = queue.size();
            boolean hasFoundAdjacentRottenTomatoes = false;

            while (size > 0) {
                size--;

                int[] entry = queue.poll();
                int row = entry[0];
                int col = entry[1];

                for (int[] dir : DIRS) {
                    int x = row + dir[0];
                    int y = col + dir[1];

                    if (isValid(x, y, m, n) && grid[x][y] == 1) {
                        hasFoundAdjacentRottenTomatoes = true;
                        grid[x][y] = 2;
                        queue.add(new int[] {x, y});
                    }
                }
            }

            if (hasFoundAdjacentRottenTomatoes) {
                time++;
            }
        }

        return time;
    }

    private boolean isValid(int x, int y, int m, int n) {
        return x >= 0 && y >= 0 && x < m && y < n;
    }
}

/*

2   1   1
0   1   1
1   0   1

*/