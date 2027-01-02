class Solution {
    public int secondHighest(String s) {
        int m1 = -1;
        int m2 = -1;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int x = ch-'0';
                if(x>m1){
                    m2 = m1;
                    m1 = x;
                }
                else if(x<m1 && x>m2){
                    m2 = x;
                }
            }
        }
        return m2;
        
    }
}