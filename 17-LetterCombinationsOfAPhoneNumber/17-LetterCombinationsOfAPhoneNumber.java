// Last updated: 11/30/2026, 7:15:57 PM
class Solution {
    public List<String> letterCombinations(String digits) {
        HashMap<String, String[]> dialPad = new HashMap<>();
        dialPad.put("1", new String[] {});
        dialPad.put("2", new String[] { "a", "b", "c" });
        dialPad.put("3", new String[] { "d", "e", "f" });
        dialPad.put("4", new String[] { "g", "h", "i" });
        dialPad.put("5", new String[] { "j", "k", "l" });
        dialPad.put("6", new String[] { "m", "n", "o" });
        dialPad.put("7", new String[] { "p", "q", "r", "s" });
        dialPad.put("8", new String[] { "t", "u", "v" });
        dialPad.put("9", new String[] { "w", "x", "y", "z" });
        dialPad.put("0", new String[] { " " });

        int n = digits.length();
        List<String> res = new ArrayList<>();
        StringBuilder str = new StringBuilder();
        String[][] digitLetters = new String[n][];

        for (int i = 0; i < n; i++) {
            String digit = String.valueOf(digits.charAt(i));
            digitLetters[i] = dialPad.getOrDefault(digit, new String[] {});
        }

        possibleCombination(0, 0, 0, n, str, res, digitLetters);
        return res;
    }

    private void possibleCombination(int idx, int i, int rec, int n, StringBuilder str, List<String> res,
            String[][] arr) {
        if (idx == n) {
            res.add(str.toString());
            return;
        }

        for (int j = 0; j < arr[idx].length; j++) {
            str.append(arr[idx][j]);
            possibleCombination(idx + 1, i, rec, n, str, res, arr);
            str.deleteCharAt(str.length() - 1);
        }
    }
}