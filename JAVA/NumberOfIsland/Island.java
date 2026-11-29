import java.util.ArrayDeque;

class Solution {
     class Pair{
        int first;
        int second;
        Pair(int first,int second){
            this.first=first;
            this.second=second;
        }
     }

     public void dfs(int row,int col,char[][] grid,int[][] vis){
        vis[row][col]=1;

        Queue<Pair> qu=new ArrayDeque<>();
        qu.offer(new Pair(row,col));

        while(!qu.isEmpty()){
            int r=qu.peek().first;
            int c=qu.peek().second;

            qu.remove();

            for(int delrow=-1;delrow<=1;delrow++){
                for(int delcol=-1;delcol<=1;delcol++){
                    if(delrow!=0 && delcol!=0) continue;
                    int rw=r+delrow;
                    int cw=c+delcol;

                    if(rw>=0 && rw<grid.length && cw>=0 && cw<grid[0].length && grid[rw][cw]=='1' && vis[rw][cw]==0){
                        qu.offer(new Pair(rw,cw));
                        vis[rw][cw]=1;
                    }
                }
            }

        }
     }


    public int numIslands(char[][] grid) {
        int rows=grid.length;
        int cols=grid[0].length;

        int [][] vis=new int[rows][cols];

        int ans=0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j]=='1' && vis[i][j]==0){
                    ans++;
                    dfs(i,j,grid,vis);
                }
            }
        }

        return ans;
    }
}