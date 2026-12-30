class Solution {
    public String kthDistinct(String[] arr, int k) {
        int a=k;
        for(int i=0; i<arr.length; i++){
            int count=0;
            for(int j=0; j<arr.length; j++){
                if(i!=j && arr[i].equals(arr[j])){
                    count++;
                }
            }
            if(count==0){
                a--;
                if(a==0){
                    return arr[i];
                }
            }
        }
        return "";
    }
}