class Solution {
    public boolean isVowel(char c){
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
    }
    public int maxVowels(String s, int k) {
        int maxV=0, left=0, vowel=0;
        for(int right=0; right<s.length(); right++){
            if(isVowel(s.charAt(right))) vowel++;
            if((right-left+1)==k){
                maxV=Math.max(maxV, vowel);
                if(isVowel(s.charAt(left))) vowel--;
                left++;
            }
        }
        return maxV;
    }
}