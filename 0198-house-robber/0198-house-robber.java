class Solution {
    public int rob(int[] nums) {
        /*
        int ans = 0;
        for(int i=0;i<nums.length;i++){
            int sum = nums[i];
            for(int j=i+2;j<nums.length;j++){
                sum += nums[j];

            }
            ans = Math.max(ans,sum);
        }
        return ans;
         */
        int n = nums.length;
        if(n==1) return nums[0];
       
        int a = 0;
        int b = 0;
        for(int i=0;i<n;i++){
            int c = Math.max(nums[i]+b,a);
            b=a;
            a=c;
        }
        return a;

    }
}