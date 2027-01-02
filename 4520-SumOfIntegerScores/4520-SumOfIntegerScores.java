// Last updated: 1/2/2027, 8:19:19 PM
class Solution {

    public void extractDigits(HashMap<Integer, Integer> map, int num) {
        while (num != 0) {
            map.put(num % 10, map.getOrDefault(num % 10, 0) + 1);
            num /= 10;
        }
    }

    public int scoresSum(int[] nums) {
        // where we will store the digits freq
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;

        for (int num : nums) {
            extractDigits(map, num);

            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if(entry.getValue() >= 2) sum += entry.getKey() * entry.getValue();
            }
            map.clear();
        }

        return sum;
    }
}