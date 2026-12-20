class Solution {
    public int countPrefixes(String[] words, String s) {
        int count = 0;
        int sn = s.length();
        for(String a : words){
            int n = a.length();
            int i = 0;
            while(i < n){
                if(sn < n || (a.charAt(i) != s.charAt(i))){
                    break;
                }
                i++;
            }
            if(i == n) count++;
        } 
        return count;  
    }
}