class Solution {
    public String largestNumber(int[] nums) {
        for(int i =0;i<nums.length;i++){
            for(int j = 0;j<nums.length -1-i;j++){
               String ab = String.valueOf(nums[j]) + String.valueOf(nums[j+1]);
               String ba = String.valueOf(nums[j+1]) + String.valueOf(nums[j]);
               if(ab.compareTo(ba)<0){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
               }
               
            }
        }
        StringBuilder  sb = new StringBuilder();
        for(int i=0;i<nums.length;i++){
            sb.append(nums[i]);
        }
        String res = sb.toString();
        if(res.charAt(0) == '0'){
            return "0";
        }
        return res;
    }
}