class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] lig=new boolean[101];
        for(int b:bulbs){
            lig[b]=!lig[b];
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=1; i<=100; i++){
            if(lig[i]){
                ans.add(i);
            }
        }
        return ans;
    }
}