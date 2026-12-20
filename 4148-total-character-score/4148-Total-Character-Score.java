class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] f=new int[26];
        int ans=0;
        for(int i=0; i<chars.length(); i++){
            f[chars.charAt(i)-'a']=limits[i];
        }
        for(char ch:word.toCharArray()){
            if(f[ch-'a']>0){
                ans++;
                f[ch-'a']--;
            }
        }
        return ans;
    }
}