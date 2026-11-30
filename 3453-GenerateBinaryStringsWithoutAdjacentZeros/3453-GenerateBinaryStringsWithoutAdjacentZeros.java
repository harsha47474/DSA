// Last updated: 11/30/2026, 7:08:45 PM
class Solution {
    public List<String> validStrings(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder chunk = new StringBuilder();
        possiblePatterns(0, chunk, res, n);
        return res;
    }

    private void possiblePatterns(int i, StringBuilder chunk, List<String> res, int n) {
        if (i == n) {
            res.add(chunk.toString());
            return;
        }

        chunk.append('1');
        possiblePatterns(i + 1, chunk, res, n);
        chunk.deleteCharAt(chunk.length() - 1);

        if (chunk.length() == 0 || chunk.charAt(chunk.length() - 1) != '0') {
            chunk.append('0');
            possiblePatterns(i + 1, chunk, res, n);
            chunk.deleteCharAt(chunk.length() - 1);
        }
    }
}