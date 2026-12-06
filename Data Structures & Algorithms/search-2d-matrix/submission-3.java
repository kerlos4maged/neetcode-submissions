class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int[] arr : matrix) {
           if( binarySearch(arr, target)!= -1){
            return true;
           }
        }
        return false;
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length-1;
        int middle = (left + right) / 2;
        while (left <= right) {
            if (arr[middle] > target) {
                right = middle - 1;
            } else if (arr[middle] < target) {
                left = middle + 1;
            } else {
                return middle;
            }
            middle = (left + right) / 2;
        }
        return -1;
    }

}
