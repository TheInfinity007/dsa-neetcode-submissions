class Solution {
    int[][] DIRS = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};

    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                // Add the indexes with value 0 to the queue. Multi source BFS
                if(grid[i][j] == 0){
                    queue.add(new int[]{i,j});
                }
            }
        }

        traverseTheLand(queue, grid, m, n);
    }


    private void traverseTheLand(Queue<int[]>queue, int[][]grid, int m, int n){
        int steps = 0;
        while(queue.size() > 0){
            int size = queue.size();

            while(size > 0){
                int[] entry = queue.poll();
                int row = entry[0];
                int col = entry[1];

                for(int[]dir: DIRS){
                    int x = row+dir[0];
                    int y = col+dir[1];

                    // Index is within bounds && the the next index is a land
                    if(isValid(x,y,m,n) && grid[x][y] == 2147483647){
                        queue.add(new int[]{x,y});
                        grid[x][y] = steps+1;
                    }
                }

                size--;
            }
            steps++;
        }
    }

    private boolean isValid(int x, int y, int m, int n){
        return x>=0 && y >= 0 && x < m && y < n;
    }
}
/*

// Step 1
L   W   C   L
L   L   L   W
L   W   L   W
C   W   L   L

// Process -> For each treasure(C), start from treasure and do the traversal. Update value if distance is less then the existing

//Step 2 -> traverse the level 1 starting from (0,2) and (3,0) and queue the neighbours for next level
L   W   C   1
L   L   1   W
1   W   L   W
C   W   L   L


// Step 3 -> pick the items from the queue for the level 2
L   W   C   1
2   2   1   W
1   W   2   W
C   W   L   L

// Step 4 -> pick the items from the queue for the level 3
3   W   C   1
2   2   1   W
1   W   2   W
C   W   3   L


// Step 5 -> pick the items from the queue for the level 4
3   W   C   1
2   2   1   W
1   W   2   W
C   W   3   4


*/