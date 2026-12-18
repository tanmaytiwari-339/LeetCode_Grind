class Solution {
    int[] parent;
    int[] rank;
    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n - 1) return -1;

        parent = new int[n];
        rank = new int[n];
        for(int i = 0; i < n ; i++){
            parent[i] = i;
            rank[i]=1;
        }
        int component = n;

        for(int[] edges : connections){

            int u = edges[0];
            int v = edges[1];

            int pu = find(u);
            int pv = find(v);

            if(pu != pv){
                union(pu,pv);
                component--;
            }
        }
        return component-1;
        
    }
    public int find(int a){
        if(parent[a] == a) return a;

        return parent[a] = find(parent[a]);

    }
    public void union(int a, int b){
        if(rank[a] < rank[b]){
            parent[a] = b;

        }else if(rank[a] > rank[b]){
            parent[b] = a;
        }else{
            parent[b] = a;
            rank[a]++;
        }
    }
}