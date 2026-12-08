class Solution {
    boolean res = true;
    void dfs(int [][] graph , int node, int u , int colors[]){

        colors[node] = u;

        for(int j=0; j<graph[node].length; j++){
            int neigbour = graph[node][j];

            if(colors[neigbour] != -1 && colors[neigbour] == u ){
                res = false;
            }

            if(colors[neigbour] == -1){
                dfs(graph , neigbour , 1-u, colors );
            }
        }
        return;
    }
    public boolean isBipartite(int[][] graph) {

        int n  = graph.length;

        int colors[] = new int[n];

        for(int i=0; i<colors.length; i++){

            colors[i] = -1;
        }

        for(int i=0; i<n; i++){
            if(colors[i] == -1){
                dfs(graph , i , 0 , colors);
            }
        }
       return res;
        
    }
}