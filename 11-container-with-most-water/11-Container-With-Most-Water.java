class Solution {
    public int maxArea(int[] height) {
        int h =0;
        int l=0;
        int i=0;
        int max =0;
        int j = height.length-1;
        while(i<j){
            h=Math.min(height[i],height[j]);
            l=j-i;
            max=Math.max(max,h*l);
            if(height[i]>height[j]) j--;
            else i++;
        }
        return max;
    }
}