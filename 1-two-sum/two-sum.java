class Solution {
    public int[] twoSum(int[] nums, int target) {
        int sum = 0;
        //int[] res = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            for(int j= i+1;j<nums.length;j++){
                sum = nums[i]+nums[j];
                if(sum==target){
                    return new int[]{i,j};
                    
                }
            }
        }
        return new int[]{};
    }
}