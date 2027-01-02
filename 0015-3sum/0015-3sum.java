class Solution {
    
    public List<List<Integer>> threeSum(int[] nums) {
        /* TC => O(n3)
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        HashSet<List<Integer>> set = new HashSet<>();
        for(int i=0;i<n-2;i++){
            for(int j=i+1;j<n-1;j++){
                for(int k=j+1;k<n;k++){
                    if((nums[i] + nums[j] + nums[k]) == 0){
                        List<Integer> res = new ArrayList<>();
                        res.add(nums[i]);
                        res.add(nums[j]);
                        res.add(nums[k]);
                        Collections.sort(res);
                        if(!set.contains(res)){
                            ans.add(res);
                            set.add(res);
                        }
                        
                    } 
                }
            }
        }
        return ans;
        */
        /* TC => O(n2)
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        for(int i=0;i<n;i++){
            HashSet<Integer> set2 = new HashSet<>();
            for(int j=i+1;j<n;j++){
                int num = 0 - nums[i] - nums[j];
                if(set2.contains(num)){
                    List<Integer> res = new ArrayList<>();
                    res.add(nums[i]);
                    res.add(nums[j]);
                    res.add(num);
                    Collections.sort(res);
                    if(!set.contains(res)){
                        ans.add(res);
                        set.add(res);
                    }
                }
                set2.add(nums[j]);

            }
        }
        return ans;
        */
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0 ; i<n ; i++ ){
            if(i!=0 && nums[i]==nums[i-1]) continue;
            int j = i+1;
            int k = n-1;
            while(j<k){
                int sum = nums[i] + nums[j] + nums[k];
                if(sum < 0) j++;
                else if(sum > 0) k--;
                else{
                    List<Integer> res = new ArrayList<>();
                    res.add(nums[i]);
                    res.add(nums[j]);
                    res.add(nums[k]);
                    ans.add(res);
                    j++;
                    k--;
                    while(j<k && (nums[j] == nums[j-1])) j++;
                    while(j<k && (nums[k] == nums[k+1])) k--;

                }
            }
        }
        return ans;
    }
}