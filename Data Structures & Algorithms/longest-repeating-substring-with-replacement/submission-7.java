class Solution {
    public int characterReplacement(String s, int k) {
       
       int left=0;
       // for count the long repeated charachter in the sequence ex:(AAABB) -> A will be the answer
       int max_frequency=0;
       
       int result =0;
        int [] letters = new int[26];

        for(int right =0; right<s.length(); right++ ){
            // Frequency Array
            max_frequency = Math.max(max_frequency, ++letters[s.charAt(right)-'A']);
            while((right-left+1)-max_frequency > k){
                --letters[s.charAt(left) - 'A'];
                left = left + 1 ;
            }
            result = Math.max(result, right-left+1);
        }

       return result;
    }
}
