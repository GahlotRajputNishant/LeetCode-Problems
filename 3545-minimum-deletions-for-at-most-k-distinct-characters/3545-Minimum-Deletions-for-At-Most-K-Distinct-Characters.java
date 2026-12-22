class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        return Arrays.stream(freq, 0, 26-k).sum();
    }
}