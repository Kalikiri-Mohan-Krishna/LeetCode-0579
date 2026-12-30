class Solution {
    /*
    public long fd(int arr[],int s,int e){
        int ma = arr[s];
        int mi = arr[s];
        for(int i=s;i<=e;i++){
            if(arr[i]>ma) ma = arr[i];
            if(arr[i]<mi) mi = arr[i];

            

        }
        return ma-mi;
    }

    public long subArrayRanges(int[] nums) {
        long ans = 0;
        
        long te = 0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                te = fd(nums,i,j);
                 ans += te;
                
                

            }
           
        }
        return ans;

        
    }
    *///TLE
     public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    public long sumMax(int[] nums) {
        int n = nums.length;
        int[] st = new int[n];
        int top = -1;

        int[] left = new int[n];
        int[] right = new int[n];

        for(int i=0;i<n;i++) {
            while(top >= 0 && nums[st[top]] <= nums[i])
                top--;

            left[i] = top == -1 ? -1 : st[top];
            st[++top] = i;
        }

        top = -1;

        for(int i=n-1;i>=0;i--) {
            while(top >= 0 && nums[st[top]] < nums[i])
                top--;

            right[i] = top == -1 ? n : st[top];
            st[++top] = i;
        }

        long ans = 0;

        for(int i=0;i<n;i++) {
            ans += (long) nums[i] * (i-left[i]) * (right[i]-i);
        }

        return ans;
    }

    public long sumMin(int[] nums) {
        int n = nums.length;
        int[] st = new int[n];
        int top = -1;

        int[] left = new int[n];
        int[] right = new int[n];

        for(int i=0;i<n;i++) {
            while(top >= 0 && nums[st[top]] >= nums[i])
                top--;

            left[i] = top == -1 ? -1 : st[top];
            st[++top] = i;
        }

        top = -1;

        for(int i=n-1;i>=0;i--) {
            while(top >= 0 && nums[st[top]] > nums[i])
                top--;

            right[i] = top == -1 ? n : st[top];
            st[++top] = i;
        }

        long ans = 0;

        for(int i=0;i<n;i++) {
            ans += (long) nums[i] * (i-left[i]) * (right[i]-i);
        }

        return ans;
    }
}