// Last updated: 12/9/2026, 9:43:56 PM
class Solution {
    public int[] avoidFlood(int[] rains) {
        Map<Integer, Integer> lastRain = new HashMap<>();
        TreeSet<Integer> sunnyDay = new TreeSet<>();
        int[] ans = new int[rains.length];

        for(int i=0; i<rains.length; i++){
            int lake = rains[i];

            if(lake == 0){
                sunnyDay.add(i);
                ans[i] = 1;
            } else {
                if(lastRain.containsKey(lake)){
                    int prevDay = lastRain.get(lake);

                    Integer dryDay = sunnyDay.higher(prevDay);

                    if(dryDay == null){
                        return new int[0];
                    }

                    ans[dryDay] = lake;
                    sunnyDay.remove(dryDay);
                }

                lastRain.put(lake, i);

                ans[i] = -1;
            }
        }

        return ans;
    }
}