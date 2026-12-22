class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        
        int[] firstStringCount=new int[26];
        int[] secondStringCount=new int[26];
        int window = s1.length();
      
        for(int i=0;i<window;i++){
            firstStringCount[s1.charAt(i)-'a']++;
            secondStringCount[s2.charAt(i)-'a']++;
        }

        if(Arrays.equals(firstStringCount,secondStringCount)){
            return true;
        }

         for(int k=window;k<s2.length();k++){
            secondStringCount[s2.charAt(k)-'a']++;          // IN
            secondStringCount[s2.charAt(k-window)-'a']--;   // OUT

            if(Arrays.equals(firstStringCount,secondStringCount)){
                return true;
            }
        }

        return false;
        
    }
}
