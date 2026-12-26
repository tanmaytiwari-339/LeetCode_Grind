class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        boolean[] a = new boolean[100];
        for(int i : bulbs){
            a[i-1]=!a[i-1];
        }
        for(int i=0;i<100;i++){
            if(a[i]==true) ans.add(i+1);
        }
        Collections.sort(ans);
        return ans;

        
    }
}