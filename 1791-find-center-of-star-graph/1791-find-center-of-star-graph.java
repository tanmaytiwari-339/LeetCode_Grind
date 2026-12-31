class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        int[] map = new int[n+1];
        for(int[] a : edges){
            map[a[0]]++;
            map[a[1]]++;
        }
        for(int i=1;i<=n;i++){
            if(map[i]==(n-1)) return i;
        }
        return 0;
        
    }
}