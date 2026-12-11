class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i=0;
        int j=0;
        while(i<s.length() && j<t.length()){
            char next = (char) ((s.charAt(i)-'a' +1)%26 +'a');
            if(s.charAt(i) == t.charAt(j) || next == t.charAt(j)){
                j++;
            }
            i++;
        }
        return (j == t.length());
    }
}