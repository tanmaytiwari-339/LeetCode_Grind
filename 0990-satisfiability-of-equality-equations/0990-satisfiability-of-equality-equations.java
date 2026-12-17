class Solution {
    int[] parent;
    int[] rank;
    public boolean equationsPossible(String[] equations) {
        parent = new int[26];
        rank = new int[26];
        for(int i=0;i<26;i++){
            parent[i] = i;
            rank[i] = 1;
        }

        for(String x : equations){
            char y = x.charAt(1);
            
            if(y=='='){
                int a = x.charAt(0) - 'a';
                int b = x.charAt(3) - 'a';
                union(a,b);
            }
        }  
        for(String y : equations){
            char x = y.charAt(1);
            if(x=='!'){
                int a = y.charAt(0) - 'a';
                int b = y.charAt(3) - 'a';
                if(find(a) == find(b)) return false;
                
            }
        } 
        return true;
    }
    public void union(int a, int b){
        int pa = find(a);
        int pb = find(b);
        if(pa==pb) return;
        if(rank[pa] < rank[pb]){
            parent[pa] = pb;
        }else if(rank[pa] > rank[pb]){
            parent[pb] = pa;
        }else{
            parent[pb] = pa;
            rank[pa]++;
        }
        
    }
    public int find(int x){
        if(parent[x] == x) return x;
        return parent[x] = find(parent[x]);  
    }
}