class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length()){
            return "";
        }
        int bestWindowSize = Integer.MAX_VALUE;
        int[] startingAndEnding= {0,0};
        int left = 0;
        int have =0;
        HashMap<Character, Integer> tWindow = new HashMap<Character, Integer>();
        HashMap<Character, Integer> sWindow = new HashMap<Character, Integer>();

        for(Character tWindwoCharValue: t.toCharArray()){
            tWindow.put(tWindwoCharValue,tWindow.getOrDefault(tWindwoCharValue,0)+1);
        }
            int need = tWindow.size();


        for(int right =0;right< s.length();right++){
            sWindow.put(s.charAt(right),sWindow.getOrDefault(s.charAt(right),0)+1);

            // check if we have the right char and the right count for increase have value
            if(tWindow.containsKey(s.charAt(right)) && sWindow.get(s.charAt(right)).equals(tWindow.get(s.charAt(right)))){
                have++;
            }

            while(have == need){
                // check if the current indexes value < bestWindow
                if((right - left + 1) < bestWindowSize){
                    bestWindowSize = right - left + 1;
                    startingAndEnding[0]= left;
                    startingAndEnding[1]= right;
                }

    // we need to check if the t window contain the value but for the left counter
    // this for decrease the count and count down have value 
                sWindow.put(s.charAt(left), sWindow.get(s.charAt(left)) - 1);
                if(tWindow.containsKey(s.charAt(left)) && sWindow.get(s.charAt(left))<tWindow.get(s.charAt(left))){
                    have--;
                }
                left++;
            }

        }


        return bestWindowSize==Integer.MAX_VALUE? "":s.substring(startingAndEnding[0] , startingAndEnding[1]+1);
    }
}
