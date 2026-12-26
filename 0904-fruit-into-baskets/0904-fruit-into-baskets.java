class Solution {
    /*
    public boolean te(int arr[],int s,int e){
        HashSet<Integer> hs = new HashSet<>();
        for(int i=s;i<=e;i++){
            hs.add(arr[i]);

        }
        if(hs.size()>2) return false;

        return true;

    }
    */
    

    public int totalFruit(int[] fruits) {
        //HashMap<boolean,Integer> hm = new HashMap<>();
        /*
        if(fruits.length<=1) return fruits.length;
        int ans = 0;
        for(int i=0;i<fruits.length;i++){
            for(int j=i;j<fruits.length;j++){
                if(te(fruits,i,j)) ans = Math.max(ans,j-i+1);


            }
        }
        return ans;
        */
        //absolute fucking TLE because of brute force i should try the optimal approach
        Map<Integer,Integer> hm = new HashMap<>();
        int l = 0;
        int ans = 0;
        for(int i=0;i<fruits.length;i++){
            hm.put(fruits[i],hm.getOrDefault(fruits[i],0)+1);
            while(hm.size()>2){
                int t = fruits[l];
                hm.put(t,hm.get(t)-1);
            
            if(hm.get(t)==0){
                hm.remove(t);
            }
            l++;
            }
            if(hm.size()<=2){
            ans = Math.max(ans,i-l+1);

        }
        }
        
        return ans;

        
    }
}