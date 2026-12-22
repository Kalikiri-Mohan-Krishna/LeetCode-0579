class Solution {
    public int minDeletion(String s, int k) {
        int fq[] = new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            fq[ch -'a']++;
        }
        Arrays.sort(fq);
        int c = 0;
        for(int i=0;i<26;i++){
            if(fq[i]>0){
                c++;

            }

        }
        if(c<=k) return 0;
        int ans = 0;
        int t = 0;
        while(c!=k){
           if(fq[t]>0){
            ans += fq[t];
            c--;
            //t++;
           }
           t++;
        }
        return ans;
        
        
        
    }
}