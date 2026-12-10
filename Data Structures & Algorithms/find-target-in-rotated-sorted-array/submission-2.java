class Solution {
    public int search(int[] nums, int target)  {

        /***
         * Steps for solution
         * 
         * 1- after rotation (higheset) numbers moved to left part &
         * (smallest) moved to right part
         * 
         * 2- so when (target) will be (bigger) than (middle) -> will moved to left part
         * 
         * 3- so when (target) will be (smaller) than (middle) -> will moved to right
         * part
         * 
         */

        int left = 0;
        int right = nums.length - 1;
        int result = -1;

        while (left <= right) {
            int middle = (right + left) / 2;
            System.out.println("Middle Value will be: " + middle);
            // middle bigger than target
            if (nums[middle] == target) {
                result = middle;
                break;
            } else if (nums[middle] >= nums[left]) {
                if (target < nums[middle] && nums[left] <= target) {
                    right = middle - 1;
                } else {

                    left = middle + 1;
                }
            } else {
                if (target > nums[middle] && nums[right] >= target) {
                    left = middle + 1;
                } else {
                    right = middle - 1;
                }
            }
        }
        return result;
    }
}
