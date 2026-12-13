class Solution {
    public String replaceDigits(String s) {
        String res ="";
        for(int i=0;i<s.length();i++){
            if(Character.isLetter(s.charAt(i))){
                res +=s.charAt(i);
                
                 if(i+1<s.length() && Character.isDigit(s.charAt(i+1))){
                     res += (char)(s.charAt(i)+(s.charAt(i+1)-'0'));
                     i++;
                 }
            }
            

        }
        return res;
    }
}