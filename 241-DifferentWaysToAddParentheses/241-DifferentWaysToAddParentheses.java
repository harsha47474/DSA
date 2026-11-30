// Last updated: 11/30/2026, 7:12:50 PM
class Solution {
    private Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        if (memo.containsKey(expression)) {
            return memo.get(expression);
        }

        List<Integer> results = new ArrayList<>();
        boolean isNumber = true;

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (ch == '*' || ch == '+' || ch == '-') {
                isNumber = false;

                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));

                for (int x : left) {
                    for (int y : right) {
                        if (ch == '*')
                            results.add(x * y);
                        else if (ch == '+')
                            results.add(x + y);
                        else
                            results.add(x - y);
                    }
                }
            }
        }

        if (isNumber)
            results.add(Integer.parseInt(expression));

        memo.put(expression, results);

        return results;
    }
}