class Solution {
    public int bulbSwitch(int n) {
        int a = 1;
        while(a*a <= n){
            a++;
        }
        return a-1;


        /*
        return (int)Math.sqrt(n);
        */
    }
}