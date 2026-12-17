class Solution {
    public int lengthOfLongestSubstring(String s) {

        int n = s.length();

        int left = 0, right = 0;
        int len = 0, maxLen = 0;
        int[] hashArr = new int[256];
        Arrays.fill(hashArr, -1);

        while (right < n) {

            char c = s.charAt(right);

            if (hashArr[c] != -1) {

                if (hashArr[c] >= left) {
                    left = hashArr[c] + 1;
                }
            }

            len = right - left + 1;
            maxLen = Math.max(len, maxLen);
            hashArr[c] = right;
            right++;
        }

        return maxLen;
    }
}