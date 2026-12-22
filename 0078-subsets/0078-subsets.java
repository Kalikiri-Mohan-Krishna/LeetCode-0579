class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int ss = 1<<n;
        List<List<Integer>> al = new ArrayList<>();
        for(int i=0;i<ss;i++){
            List<Integer> c = new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i&(1<<j))!=0) c.add(nums[j]);
            }
            al.add(c);
        }
        return al;
        
    }
}