class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        for(int i = 0;i<nums.length;i++){
            res.add(Arrays.asList(nums[i]));
            for(int j = i+1;j<nums.length;j++){
                res.add(Arrays.asList(nums[i], nums[j]));

            }
        }
        if(nums.length > 1){
        List<Integer> list = new ArrayList<>();
        for(int i : nums){
            list.add(i);

        }
        res.add(list);
        }
        Set<List<Integer>> set = new HashSet<>();
        for(List<Integer> l : res){
            set.add(l);
        }
        return new ArrayList<>(set);
        
    }
}
