// Last updated: 11/30/2026, 7:14:01 PM
class Solution {
    public List<List<String>> partition(String s) {
        int n = s.length();
        List<String> chunk = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();
        stringPartition(0, s, chunk, res, n);
        return res;
    }

    private void stringPartition(int idx, String s, List<String> chunk, List<List<String>> res, int n) {
        if (idx == n) {
            res.add(new ArrayList<>(chunk));
            return;
        }

        for (int end = idx; end < n; end++) {
            String sub = s.substring(idx, end + 1);
            if (isPalindrome(sub)) {
                chunk.add(sub);
                stringPartition(end + 1, s, chunk, res, n);
                chunk.remove(chunk.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String sub) {
        int left = 0;
        int right = sub.length() - 1;

        while (left < right) {
            if (sub.charAt(left) != sub.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
