class Solution {
    /*
    public boolean isp(String s){
        String sb = new StringBuilder(s).reverse().toString();
        return sb.equals(s);

    }
    */
    public String longestPalindrome(String s) {
        //brute force
        //initialize a sliding window and check if it is a palindrome if yes then make it as answer until a string with larger length apprars
        //String x = s.toLowerCase();
        /** 
        String x = s;
        String ans = "";
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String t = x.substring(i,j+1);
                if(isp(t)==true){
                    int n = t.length();
                    int m = ans.length();
                    if(n>m) ans = t;
                }


            }
        }
        return ans;
        //bruteforce works fine but give me TLE fuck this and my life cause i dont have one
*/
int n = s.length();
        String res = "";

        for(int i = 0;i<n;i++){
            // Odd length palindrome
            int st = i,end = i;
            while(st>=0&&end<n&&s.charAt(st)==s.charAt(end)){
                st--;
                end++;
            }
            String temp = s.substring(st+1,end);
            if(temp.length()>res.length())res=temp;

            // Even length palindrome
            st = i;
            end = i+1;
            while(st>=0&&end<n&&s.charAt(st)==s.charAt(end)){
                st--;
                end++;
            }
            temp = s.substring(st+1,end);
            if(temp.length()>res.length())res=temp;
        }

        return res;
        
    }
}