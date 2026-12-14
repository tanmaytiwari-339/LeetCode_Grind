class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<Integer>());
        }
        for(int[] i : prerequisites){
            int a = i[0];
            int b = i[1];
            adj.get(b).add(a);
            inDegree[a]++;
        }

        return topologicalSort(adj,inDegree,numCourses);
    }
    public boolean topologicalSort(ArrayList<ArrayList<Integer>> adj,int[] inDegree,int n){
        Queue<Integer> queue = new LinkedList<>();

        for(int i=0;i<n;i++){
            if(inDegree[i]==0){
                queue.offer(i);
            }
        }
        int count = 0;

        while(!queue.isEmpty()){
            
            int ele = queue.poll();
            count++;
            ArrayList<Integer> ad = adj.get(ele);
            for(int i : ad){
                inDegree[i]--;
                if(inDegree[i]==0){
                    queue.offer(i);
                }

            }
        }
        if(count == n) return true;
        return false;
    }
}