class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0 ; i<numCourses ; i++){
            adj.add(new ArrayList<Integer>());
        }
        for(int[] a : prerequisites){
            int x = a[0];
            int y = a[1];
            adj.get(y).add(x);
        }
        boolean[] visited = new boolean[numCourses];
        boolean[] inRec = new boolean[numCourses];
        for(int i = 0; i < numCourses ; i++){
            if(!visited[i]){
                if(dfs(adj,visited,inRec,i)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean dfs(ArrayList<ArrayList<Integer>> adj,boolean[] visited,boolean[] inRec, int i){
        visited[i]=true;
        inRec[i] = true;
        ArrayList<Integer> ad = adj.get(i);
        for(int j : ad){
            if(!visited[j]){
                if(dfs(adj,visited,inRec,j)){
                    return true;
                }
            }else if(inRec[j]) return true;
        }
        inRec[i] = false;
        return false;
    }
}