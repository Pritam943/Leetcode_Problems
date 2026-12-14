class Solution {
    public int minGroups(int[][] intervals) {

        int n = intervals.length;
        int[] arr = new int[n];
        int[] dep = new int[n];

        for (int i = 0; i < n; i++) {

            arr[i] = intervals[i][0];
            dep[i] = intervals[i][1];
        }

        Arrays.sort(arr);
        Arrays.sort(dep);

        int count = 0;
        int maxCount = 0;

        int i = 0, j = 0;

        while (i < n) {

            if (arr[i] <= dep[j]) {
                count += 1;
                i++;
            } else {
                count -= 1;
                j++;
            }
            maxCount = Math.max(count, maxCount);
        }

        return maxCount;
    }
}