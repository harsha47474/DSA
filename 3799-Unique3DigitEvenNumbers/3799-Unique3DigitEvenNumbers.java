// Last updated: 11/30/2026, 7:08:42 PM
class Solution {
    int count = 0;

    public int totalNumbers(int[] digits) {
        Set<Integer> set = new HashSet<>();
        boolean[] visited = new boolean[digits.length];
        countTheNumbers(0, digits, 0, digits.length, set, visited);
        return set.size();
    }

    private void countTheNumbers(int index, int[] digits, int num, int n, Set<Integer> set, boolean[] visited) {
        if (index == 3) {
            if ((num & 1) == 0)
                set.add(num);
            return;
        }

        for (int i = 0; i < n; i++) {
            if (index == 0 && digits[i] == 0)
                continue;
            if (visited[i])
                continue;
            visited[i] = true;
            countTheNumbers(index + 1, digits, num * 10 + digits[i], n, set, visited);
            visited[i] = false;
        }
    }
}