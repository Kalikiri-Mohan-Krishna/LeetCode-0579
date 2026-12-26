class Solution {
    
    public int maxScore(int[] cardPoints, int k) {
        /* 
        int n = cardPoints.length;
        int ans = 0;
        for(int i=0;i<=k;i++){
            int fs = 0;
            int bs = 0;
            for(int j=0;j<i;j++){
                fs += cardPoints[j];
                

            }
            for(int j=0;j<k-i;j++){
                bs += cardPoints[n-j-1];
            }
            
            ans = Math.max(ans,fs+bs);

        }
        return ans;
        */
        //40/41 cases passed some body fuck the planet
        int n = cardPoints.length;
        int ans = 0;
        int sum = 0;
        for(int i=0;i<k;i++){
            sum += cardPoints[i];
        }
        ans = sum;
        for(int i=0;i<k;i++){
            sum -= cardPoints[k-i-1];
            sum += cardPoints[n-i-1];
            ans = Math.max(ans,sum);
        }
        return ans;
        
    }
}