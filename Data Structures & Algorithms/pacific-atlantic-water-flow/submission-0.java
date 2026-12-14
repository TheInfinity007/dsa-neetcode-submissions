class Solution {
    int[][] DIRS = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        
        int m = heights.length;
        int n = heights[0].length;

        int[][] visitedPacific = new int[m][n];
        int[][] visitedAtlantic = new int[m][n];

        // Approach
        // Flowing the water reverse i.e from ocean to land.
        // find the land covered by the pacific. Track via visited pacific
        // find the land covered by the atlantic. Track via visited atlantic
        // loop through all the indexes. and if that index is present in both visited, add it to result


        // DFS for pacific from left to right. Like water flowing from the left end to the land
        for(int i = 0; i < m; i++){
            dfs(heights, visitedPacific, i, 0, m, n);
        }

        // DFS for pacific from left to right. Like water flowing from the top end to the land
        for(int i = 0; i < n; i++){
            dfs(heights, visitedPacific, 0, i, m, n);
        }
        

        // DFS for atlantic from right to left. Like water flowing from the right end to the land
        for(int i = 0; i < m; i++){
            dfs(heights, visitedAtlantic, i, n-1, m, n);
        }

        // DFS for atlantic from bottom to top. Like water flowing from the bottom end to the land
        for(int i = 0; i < n; i++){
            dfs(heights, visitedAtlantic, m-1, i, m, n);
        }

        // print(visitedAtlantic);

        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(visitedPacific[i][j] == 1 && visitedAtlantic[i][j] == 1){
                    result.add(new ArrayList<>(List.of(i, j)));
                }
            }
        }

        return result;
    }

    private void print(int[][] visited){
        for(int i = 0; i < visited.length; i++){
            for(int j = 0; j < visited[0].length; j++){
                System.out.print(visited[i][j] + " ");
            }
            System.out.println();
        }
    }

    private void dfs(int[][] heights, int[][]visited, int row, int col, int m, int n){
        if(visited[row][col] == 1){
            return;
        }

        visited[row][col] = 1;

        for(int[]dir: DIRS){
            int x = row + dir[0];
            int y = col + dir[1];

            if(isValid(x, y, m, n) && heights[x][y] >= heights[row][col]){
                dfs(heights, visited, x, y, m, n);
            }
        }
    }

    private boolean isValid(int x, int y, int m, int n){
        return x >= 0 && y >= 0 && x < m && y < n;
    }
}