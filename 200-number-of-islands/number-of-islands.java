class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
            if(grid[i][j]=='1' && vis[i][j]==false){
                dfs(i,j,vis,grid);
                count++;
            }
            }
        }
        return count;
    }
        public void dfs(int i,int j,boolean[][] vis,char[][] grid){
        int n = grid.length;
        int m = grid[0].length;
            vis[i][j] = true;
            if(i+1<n && grid[i+1][j]=='1' && vis[i+1][j]==false)dfs(i+1,j,vis,grid);
            if(i-1>=0 && grid[i-1][j]=='1' && vis[i-1][j]==false)dfs(i-1,j,vis,grid);
            if(j+1<m && grid[i][j+1]=='1' && vis[i][j+1]==false)dfs(i,j+1,vis,grid);
            if(j-1>=0 && grid[i][j-1]=='1' && vis[i][j-1]==false)dfs(i,j-1,vis,grid);
        }
}