class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        /*
        List<List<Integer>> ans = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        int n = nums.length;
        for(int i = 0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    for(int l=k+1;l<n;l++){
                        if(nums[i] + nums[j] + nums[k] + nums[l]  == target){
                            List<Integer> res = new ArrayList<>();
                            res.add(nums[i]);
                            res.add(nums[j]);
                            res.add(nums[k]);
                            res.add(nums[l]);
                            Collections.sort(res);
                            if(!set.contains(res)){
                                ans.add(res);
                                set.add(res);
                            }
                        }
                    }
                }
            }
        }
        return ans;
        */
        /*
        List<List<Integer>> ans = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        int n = nums.length;
        for(int i = 0;i<n;i++){
            for(int j=i+1;j<n;j++){
                HashSet<Integer> set2 = new HashSet<>();
                for(int k=j+1;k<n;k++){
                    int sum = target - nums[i]-nums[j]-nums[k];
                    if(set2.contains(sum)){
                        List<Integer> res = new ArrayList<>();
                        res.add(nums[i]);
                        res.add(nums[j]);
                        res.add(nums[k]);
                        res.add(sum);
                        Collections.sort(res);
                        if(!set.contains(res)){
                            ans.add(res);
                            set.add(res);
                        }
                    }
                    set2.add(nums[k]);
                }
            }
        }
        return ans;
        */
        List<List<Integer>> ans = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i=0;i<n;i++){
            if(i>0 && nums[i-1]==nums[i]) continue;
            for(int j=i+1;j<n;j++){
                if(j !=i+1 && nums[j]==nums[j-1]) continue;
                int k = j+1;
                int l = n-1;
                while(k<l){
                    long sum = (long) nums[i]+nums[j]+nums[k]+nums[l];
                    if(sum==target){
                        List<Integer> res = new ArrayList<>();
                        res.add(nums[i]);
                        res.add(nums[j]);
                        res.add(nums[k]);
                        res.add(nums[l]);
                        if(!set.contains(res)){
                            ans.add(res);
                            set.add(res);
                        }
                        k++;
                        l--;
                        while(k<l && nums[k]==nums[k-1]) k++;
                        while(k<l && nums[l]==nums[l+1]) l--;
                    }else if(sum < target) k++;
                    else l--;

                }
                
            }

        } 
        return ans;
    }
}