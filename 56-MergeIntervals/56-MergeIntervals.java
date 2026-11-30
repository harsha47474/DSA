// Last updated: 11/30/2026, 7:15:12 PM
class Solution {
    public int[][] merge(int[][] intervals) {

        // Step 1: sort intervals by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();

        // Step 2: iterate through intervals
        for (int[] interval : intervals) {

            // if list is empty OR no overlap
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
            } 
            // overlap → merge
            else {
                merged.get(merged.size() - 1)[1] =
                        Math.max(merged.get(merged.size() - 1)[1], interval[1]);
            }
        }

        // Step 3: convert list to array
        return merged.toArray(new int[merged.size()][]);
    }
}
