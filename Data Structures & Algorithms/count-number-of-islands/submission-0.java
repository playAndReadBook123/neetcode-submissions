class Solution {

    char[][] grid;
    int rows = 0;
    int cols = 0;
    boolean[][] visited;
    public int numIslands(char[][] grid) {
        
        this.grid = grid;
        this.rows = grid.length;
        this.cols = grid[0].length;

        visited = new boolean[rows][cols];

        int numOfIsland = 0;
        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){

                if(dfs(r, c)){
                    numOfIsland++;
                }
            }
        }

        return numOfIsland;
    }

    boolean dfs(int r, int c){
        if(r < 0 || c < 0 || r >= rows || c >= cols || visited[r][c] 
        || grid[r][c] == '0')  {
            return false;
        }

        visited[r][c] = true;

        dfs(r+1, c);
        dfs(r-1, c);
        dfs(r, c+1);
        dfs(r, c-1);

        return true;
    }
}
