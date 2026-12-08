class Solution {
    int x[] ={-1, 1, 0, 0};
    int y[] ={0, 0, -1 , 1};
    boolean isValid(int [][] grid , int n , int m , int i, int j){

        if(i<0 || i>=n || j<0 || j>=m){
            return false;
        }else{
            return true;
        }

    }

    public int orangesRotting(int[][] grid) {

       int n = grid.length;
       int m = grid[0].length;
       int i;
       int j;
       Queue <int[]> q = new LinkedList<>();
       int time = 0;
       int fresh = 0;
       int h[] = new int[2];

       for(i=0; i<n; i++){
        for(j=0; j<m; j++){
            if(grid[i][j] == 2){
                q.add(new int[]{i , j});
                grid[i][j] = -2;
            }
            else if(grid[i][j] == 1){
                fresh++;
            }
        }
       }

       while(!q.isEmpty() && fresh>0){

        time++;
        int s = q.size();

        while(s-- >0){
           h = q.peek();
            q.remove();

          int r = h[0];
          int c = h[1];
            for(int k=0; k<x.length; k++){
                 int row =  r + x[k];
                 int col = c + y[k];

                if(isValid(grid , n , m, row, col) && grid[row][col] == 1){
                q.add(new int[]{row , col});
                grid[row][col] = -2;
                fresh--;
            }
                 
            }
            

           
        }
    }

       if(fresh > 0){
        return -1;
       }
       return time;
        
    }
}