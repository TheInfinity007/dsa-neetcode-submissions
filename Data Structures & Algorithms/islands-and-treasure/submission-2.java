class Solution {

    int[][] DIRS = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};

    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 0){
                    reachToLand(grid, i, j, m, n);
                }
            }
        }        
    }

    private void reachToLand(int [][] grid, int row, int col, int m, int n){
        

        Queue<int[]> queue = new LinkedList<>();

        queue.add(new int[]{row, col});

        int steps = 0;
        while(!queue.isEmpty()){
            int size = queue.size();

            while(size > 0){
                int[] entry = queue.poll();

                int r = entry[0];
                int c = entry[1];

                for(int[]dir: DIRS){
                    int x = r + dir[0];
                    int y = c + dir[1];

                    // index are not out of bounds && is not water && is not a chest 
                    // && prevent backtrack 
                    // && new index has a greater path length
                    if(isValid(x, y, m, n) && grid[x][y] != -1 && grid[x][y] != 0
                        && grid[x][y] > steps+1
                    ){
                        queue.add(new int[]{x, y});
                        grid[x][y] = steps+1;
                    }
                }
                size--;
            }

            // System.out.println(queue);
            // Iterator<int[]> iter = queue.iterator();

            // while(iter.hasNext()){
            //     int[] item = iter.next();
            //     System.out.println(item[0] + " " + item[1]);
            // }
            steps++;
            // break;
        }
    }

    private boolean isValid(int r, int c, int m, int n){
        return r >= 0 && c >= 0 && r < m && c < n;
    }
}


/*
L   W   C   L
L   L   L   W
L   W   L   W
C   W   L   L


4   W   C   1
3   2   1   W
4   W   2   W
C   W   3   4


3   W   C   1
2   2   1   W
1   W   2   W
C   W   3   4

*/
