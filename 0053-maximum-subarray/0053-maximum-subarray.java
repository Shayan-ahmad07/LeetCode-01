class Solution {
    public int maxSubArray(int[] nums) {
        int n= nums.length;
        int sum=0;
        int highsum=Integer.MIN_VALUE;
        for(int i=0;i<n; i++){
             sum= sum+nums[i];
             highsum = Math.max(sum, highsum);;
             if(sum<0){
              sum=0;
             }
        }
        return highsum;
    }
}