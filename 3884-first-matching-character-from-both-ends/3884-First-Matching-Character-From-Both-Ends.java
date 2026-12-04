class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        if(s.length()==0  || s.length()==1) return 0;
        for(int i=0; i<n; i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                return i;
            }
        }
        return -1;
    }
}