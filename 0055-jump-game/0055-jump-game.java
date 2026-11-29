class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {
            // If the current index is beyond the farthest point we can reach, we are stuck
            if (i > maxReach) {
                return false;
            }

            // Update the farthest reachable index from our current position
            maxReach = Math.max(maxReach, i + nums[i]);

            // Early exit if we can already reach or pass the last index
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }

        return true;
    }
}
