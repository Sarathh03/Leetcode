class Solution {
    public int minimumBuckets(String hamsters) {
        int c = 0;
        char[] arr = hamsters.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i] == 'H'){
                if(i>0 && arr[i-1] =='B'){
                    continue;
                }
                if(i<arr.length-1 && arr[i+1] == '.'){
                    arr[i+1] = 'B';
                    c++;
                }
                else if(i>0 && arr[i-1] == '.'){
                    arr[i-1] = 'B';
                    c++;
                }
                else{
                    return -1;
                }
            }
        }
        return c;
    }
}