class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] a : operations){
            int old = a[0];
            int ne = a[1];
            int pos = map.get(old);
            nums[pos] =ne;
            map.put(ne,pos);
            
        }
        return nums;
        
    }
}