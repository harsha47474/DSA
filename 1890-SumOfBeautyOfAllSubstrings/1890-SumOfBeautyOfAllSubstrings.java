// Last updated: 11/30/2026, 7:10:07 PM
class Solution {
    public int beautySum(String s) {
        int totalBeauty = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int[] freq = new int[26];

            for (int j = i; j < n; j++) {
                int charIdx = s.charAt(j) - 'a';
                freq[charIdx]++;

                int maxF = 0;
                int minF = Integer.MAX_VALUE;

                for (int k = 0; k < 26; k++) {
                    if (freq[k] > 0) {
                        maxF = Math.max(maxF, freq[k]);
                        minF = Math.min(minF, freq[k]);
                    }
                }


                totalBeauty += (maxF - minF);
            }
        }

        return totalBeauty;
    }
}
