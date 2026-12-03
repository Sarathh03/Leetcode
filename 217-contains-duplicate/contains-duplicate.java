class Solution {
    public boolean containsDuplicate(int[] nums) {
        boolean val = false;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue()>1){
                val = true;
            }
        }
        return val;
    }
}