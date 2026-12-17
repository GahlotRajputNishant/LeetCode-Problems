class Solution {
    public String getHint(String secret, String guess) {
        int bulls=0, cows=0;
        int[] number=new int[10];
        for(int i=0; i<secret.length(); i++){
            if(secret.charAt(i)==guess.charAt(i)) bulls++;
            else{
                if(number[secret.charAt(i)-'0']++<0) cows++;
                if(number[guess.charAt(i)-'0']-->0) cows++;
            }
        }
        return bulls+"A"+ cows+"B";
    }
}