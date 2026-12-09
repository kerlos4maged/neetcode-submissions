class Solution {
    public int findMin(int[] nums)  {

        /***
         * Solution will be
         * 
         * 1- we need to set left and right
         * 
         * 2- checking if the middle > right part => you compare with right only
         * 
         * 3- final position or smallest value will be the middle 
         * 
         * 
         */
        // int result = 0;
        int left = 0;
        int right = nums.length - 1;
        int middle = (left + right) / 2;
        while (left < right) {
            if (nums[middle] > nums[right]) {
                left = middle + 1;
            } else {
                right = middle;
            }
            middle = (left + right) / 2;
        }

        return nums[middle];
    }
}
