public class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> indexOfItems = new Stack<>();
        int[] result = new int[temperatures.length];

        indexOfItems.push(0);

        for (int ind = 1; ind < temperatures.length; ind++) {
            while (!indexOfItems.isEmpty() 
            && temperatures[indexOfItems.peek()] < temperatures[ind]) {
                int currentIndex = indexOfItems.peek();
                    result[currentIndex] = ind - currentIndex;
                    indexOfItems.pop();
               
            }
            indexOfItems.push(ind);
        }

        return result;
    }
}