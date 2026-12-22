class Solution {
    public int minDeletion(String s, int k) {
        int[] set = new int[26];
        for(int i=0; i < s.length(); i++){
            char ch = s.charAt(i);
            set[ch-'a']++;
        }
        Arrays.sort(set);
        int i = 0;
        while(i<26 && set[i]==0) i++;
        int j=26-i-k;
        int ans = 0;
        for(int y=0; y < j;y++){
            ans+=set[i];
            i++;
        }
        return ans;
        
        
    }
}