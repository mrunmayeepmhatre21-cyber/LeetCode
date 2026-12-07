class Solution {
    public int numIslands(char[][] grid) {
        int islands =0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == '1'){
                    islands++;
                    dfs(grid , i, j);
                }
            }
        }
        return islands;
    }
    public void dfs(char[][]grid, int row, int col){
        if(row<0 || col<0 || row>= grid.length || col>= grid[0].length || grid[row][col] == '0'){
         return;
        }

        // Mark current land as visited
        grid[row][col] = '0';

        // Explore all four directions
        dfs(grid, row - 1, col); // Up
        dfs(grid, row + 1, col); // Down
        dfs(grid, row, col - 1); // Left
        dfs(grid, row, col + 1); // Right
    }
}