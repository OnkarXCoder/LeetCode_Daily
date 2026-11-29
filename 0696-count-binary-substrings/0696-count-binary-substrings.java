class Solution {
    public int countBinarySubstrings(String s) {
        int res=0,prev=0,st=1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)) st++;
            else{
                prev=st;
                st=1;
            }
            if(st<=prev) res++; 
        }
        return res;
    }
}