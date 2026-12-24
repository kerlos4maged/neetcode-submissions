class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {  
        int[] result = new int[nums.length-k+1];
        Deque<Integer> queue = new ArrayDeque<>();
       for(int i =0;i<nums.length;i++){
          if (!queue.isEmpty() && queue.peekFirst() <= i - k) {
                queue.pollFirst();
            }

            // 2. remove from back: smaller than the new number
            while (!queue.isEmpty() && nums[queue.peekLast()] < nums[i]) {
                queue.pollLast();
            }

            // 3. add the new index
            queue.addLast(i);

            // 4. window is ready: save the max
            if (i >= k - 1) {
                result[i - k + 1] = nums[queue.peekFirst()];
            }
       }

    return result;
    }
}
