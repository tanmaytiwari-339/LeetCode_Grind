class Solution {
    public int findCircleNum(int[][] isConnected) {
        int v = isConnected.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<v;i++){
            adj.add(new ArrayList<Integer>());
        }
        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                if(isConnected[i][j] == 1){
                    adj.get(i).add(j);
                }
            }
        }
        int check = 0;
        boolean[] visited = new boolean[v];
        
        for(int i=0;i<v;i++){
            if(!visited[i]){
                dfs(adj,visited,i);
                check++;
            }
        }
        return check;
        
    }
    public void dfs(ArrayList<ArrayList<Integer>> adj,boolean[] visited,int i){
        visited[i]=true;

        ArrayList<Integer> p = adj.get(i);

        for(int a : p){
            if(!visited[a]){
                dfs(adj,visited,a);
            }
        }
    }
}