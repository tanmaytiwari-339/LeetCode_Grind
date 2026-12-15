class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[numCourses];

        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] a : prerequisites){
            int x = a[0];
            int y = a[1];

            adj.get(y).add(x);

            inDegree[x]++;
        }

        return topologicalSort(adj,inDegree,numCourses);
        
    }
    public int[] topologicalSort(ArrayList<ArrayList<Integer>> adj, int[] inDegree,int n){
        int[] ans = new int[n];
        int s = 0;
        
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(inDegree[i]==0) queue.offer(i);
        }

        while(!queue.isEmpty()){
            int ele = queue.poll();
            ans[s++] = ele;
            ArrayList<Integer> ad = adj.get(ele);
            for(int j : ad){
                inDegree[j]--;
                if(inDegree[j]==0){
                    queue.offer(j);
                }
            } 
        }
        if(s==n) return ans;
        return new int[]{};

    }
}