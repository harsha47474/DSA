// Last updated: 11/30/2026, 7:12:41 PM
class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> output = new ArrayList<>();
        dfs(0, "", num, target, 0, 0, output);
        return output;
    }

    private static void dfs(int index, String str, String num, int target, long res, long prev, List<String> output) {
        if (index == num.length()) {
            if (res == target) {
                output.add(str);
            }
            return;
        }

        for (int i = index; i < num.length(); i++) {
            if (i > index && num.charAt(index) == '0') {
                break;
            }

            String part = num.substring(index, i + 1);
            Long partLong = Long.parseLong(part);

            if (str.isEmpty()) {
                dfs(i + 1, part, num, target, partLong, partLong, output);
            } else {
                dfs(i + 1, str + "+" + part, num, target, res + partLong, partLong, output);
                dfs(i + 1, str + "-" + part, num, target, res - partLong, -partLong, output);
                dfs(i + 1, str + "*" + part, num, target, res - prev + prev * partLong, prev * partLong, output);
            }
        }
    }
}