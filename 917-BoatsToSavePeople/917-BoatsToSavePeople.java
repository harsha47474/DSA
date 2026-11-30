// Last updated: 11/30/2026, 7:11:25 PM
class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int n = people.length;
        int boats = 0;
        int left = 0;
        int right = n - 1;

        Arrays.sort(people);

        while (left <= right) {
            int sum = people[left] + people[right];
            if (sum <= limit){
                boats++;
                left++;
                right--;
            }else{
                right--;
                boats++;
            }
        }

        return boats;
    }
}