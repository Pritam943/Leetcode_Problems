class Solution {

    static class meeting {
        int start;
        int end;

        meeting(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    public int eraseOverlapIntervals(int[][] intervals) {

        int n = intervals.length;

        meeting[] meetings = new meeting[n];

        for (int i = 0; i < n; i++) {

            meetings[i] = new meeting(intervals[i][0], intervals[i][1]);

        }

        Arrays.sort(meetings, (a, b) -> {
            if (a.end != b.end) {
                return Integer.compare(a.end, b.end);
            } else {
                return Integer.compare(a.start, b.start);
            }
        });

        int ans = 0;
        int lastTime = meetings[0].end;

        for (int i = 1; i < n; i++) {

            if (meetings[i].start >= lastTime) {
                lastTime = meetings[i].end;
            } else {
                ans++;
            }
        }

        return ans;

    }
}