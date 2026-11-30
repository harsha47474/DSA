// Last updated: 11/30/2026, 7:11:20 PM
class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int maxCount = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        int l = 0;
        int r = 0;

        while (r < n) {
            map.put(fruits[r], map.getOrDefault(fruits[r], 0) + 1);

            while (map.size() >= 3 ) {
                map.put(fruits[l], map.get(fruits[l]) - 1);
                if (map.get(fruits[l]) == 0){
                    map.remove(fruits[l]);
                }
                l++;
            }
            maxCount = Math.max(maxCount, r - l + 1);
            r++;
        }

        return maxCount;
    }
}