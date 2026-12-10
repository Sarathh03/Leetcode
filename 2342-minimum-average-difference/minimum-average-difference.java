class Solution {
    public int minimumAverageDifference(int[] nums) {
        long  totalsum = 0;
        for(int i=0;i<nums.length;i++){
            totalsum+=nums[i];
        }
        long  mindiff = Integer.MAX_VALUE;
        long  leftsum = 0;
        long  rightsum = 0;
        int  res = 0;
        for(int i=0;i<nums.length;i++){
            rightsum = totalsum-leftsum-nums[i];
            long  leftcount = i+1;
            long  rightcount = nums.length-i-1;
            long  leftavg = (leftsum +  nums[i])/leftcount;
             long  rightavg =0;
            if(rightcount!=0){
                rightavg = rightsum/rightcount;
            }

            long  diff = Math.abs(leftavg - rightavg);
            if(diff<mindiff){
                mindiff = diff;
                res = i;
            }
            leftsum += nums[i];
        }
        return res;
    }
}