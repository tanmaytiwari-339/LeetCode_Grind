class Solution {
    public int findCircleNum(int[][] isConnected) {

        int v = isConnected.length;
        int check = 0;
        boolean[] visited = new boolean[v];
        for(int i=0;i<v;i++){
            if(!visited[i]){
                dfs(isConnected,visited,i);
                check++;
            }
        }
        return check;
        
    }
    public void dfs(int[][] isConnected,boolean[] visited,int i){
        visited[i]=true;

        for(int a=0;a<isConnected.length;a++){
            if(!visited[a] && isConnected[i][a]==1){
                dfs(isConnected,visited,a);
            }
        }
    }
}