class Solution {
    public int scoreOfString(String s) {
        int result=0;
       for(int letter =1 ; letter< s.length(); letter++){
        result+=Math.abs( s.charAt(letter-1) - s.charAt(letter));
       } 
       return result;
    }
}