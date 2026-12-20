class Solution {
    public int lengthOfLongestSubstring(String s) {
        int fixedPointer=0;
        HashSet<Character> seen= new HashSet<>();
        int result=0;

        for(int x=0; x< s.length();x++){
            while(seen.contains(s.charAt(x))){
                seen.remove(s.charAt(fixedPointer));
                fixedPointer++;
            }
            seen.add(s.charAt(x));
            result = Math.max(result, x-fixedPointer+1);
        }

        return result;
    }
}
