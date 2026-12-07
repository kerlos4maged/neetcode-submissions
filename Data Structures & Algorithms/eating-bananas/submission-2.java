public class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int biggestPiels = 0;
        // first step -> getting the bigest number in piles
        for (int maxPile : piles) {
            biggestPiels = Math.max(biggestPiels, maxPile);
        }
        // second step -> create the list of size from the biggest pile and fill it
        // int[] kArray = new int[biggestPiels];
        // for (int i = 1; i <= biggestPiels; i++) {
        //     kArray[i - 1] = i;
        // }

        // third step -> start in implement binarySearch
        long left = 1;
        long right = biggestPiels;
        long middle = (left + right) / 2;
        long result = 0;
        /**
         * you need to get pile || (pile[i]/kArray[middle]) + (pile[i]/kArray[middle])
         * +.... || (pile[i]/kArray[NewMiddle])
         * 
         */
        while (left <= right) {
            // create current total piles variable
            int total = 0;
            for (int index = 0; index < piles.length; index++) {
                double pile = piles[index];
                double k = middle;
                total = (int) (total + Math.ceil(pile / k));
            }
            // compare bettween current total of k (hours to eat bananes) and hours
            if (total <= h) {
                right = middle - 1;
                result = middle;
            } else if (total > h) {
                left = middle + 1;
            }
            middle = (left + right) / 2;
        }

        return (int) result;
    }
}