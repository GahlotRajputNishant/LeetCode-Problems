class Solution {
    public int minEatingSpeed(int[] nums, int h) {
        int high=1;
        int low=1;
        for(int i=0; i<nums.length; i++){
            high=Math.max(high, nums[i]);
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            long time=0;
            for(int j=0; j<nums.length; j++){
                time +=(nums[j] + mid-1L)/mid;
            }
            if(time<=h){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;

    }
}