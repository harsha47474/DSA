// Last updated: 11/30/2026, 7:10:33 PM
class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int[] arr: reservedSeats){
            int row = arr[0];
            int seats = arr[1];

            map.put(row, map.getOrDefault(row, 0) | (1 << seats));
        }

        int result = 0;
        result += (n - map.size()) * 2;

        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            boolean groupA = (entry.getValue() & (1<<2 | 1<<3 | 1<<4 | 1<<5)) > 0?false: true;
            boolean groupB = (entry.getValue() & (1<<4 | 1<<5 | 1<<6 | 1<<7)) > 0? false: true;
            boolean groupC = (entry.getValue() & (1<<6 | 1<<7 | 1<<8 | 1<<9)) > 0? false: true;

            if(groupA && groupC) result+=2;
            else if(groupA || groupB || groupC) result += 1;
        }

        return result;
    }
}