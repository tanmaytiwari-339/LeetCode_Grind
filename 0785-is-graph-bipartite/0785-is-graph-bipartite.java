class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];

        for(int i=0;i<n;i++){
            color[i] = -1; 
        }
        for(int i = 0 ; i < n ;i++){
            if(color[i]==-1){
                if(!dfs(graph,color,i,1)) return false;
            }
        }
        return true;
        
    }
    public boolean dfs(int[][] graph,int[] color,int cur, int col){
        color[cur]=col;
        int[] adj = graph[cur];
        for(int a : adj){
            if(color[a]==col) return false;
            if(color[a]==-1){
                int colorOfV = 1 - col;
                if(!dfs(graph,color,a,colorOfV)) return false;
            }
        }
        return true;
    }
}